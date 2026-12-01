package org.gusdb.fgputil.web.servlet;

import static org.gusdb.fgputil.functional.Functions.getMapFromKeys;
import static org.gusdb.fgputil.iterator.IteratorUtil.toIterable;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

import org.gusdb.fgputil.collection.ReadOnlyHashMap;
import org.gusdb.fgputil.collection.ReadOnlyMap;
import org.gusdb.fgputil.web.HttpMethod;
import org.gusdb.fgputil.web.RequestData;
import org.gusdb.fgputil.web.SessionProxy;

/**
 * Facade over HttpServletRequest that simplifies some common calls to and manipulations of
 * HttpServletRequest.
 * 
 * @author rdoherty
 */
public class HttpRequestData implements RequestData {

  private final HttpServletRequest _request;

  public HttpRequestData(HttpServletRequest request) {
    _request = request;
  }

  @Override
  public String getNoContextUri() {
    int port = _request.getServerPort();
    String portPart = port == 80 || port == 443 ? "" : ":" + port;
    return (
      _request.getScheme() + "://" +
      getServerName() + portPart
    );
  }

  @Override
  public String getContextUri() {
    return getNoContextUri() + _request.getContextPath();
  }

  @Override
  public String getQueryString() {
    return _request.getQueryString();
  }

  @Override
  public HttpMethod getMethod() {
    return HttpMethod.getValueOf(_request.getMethod());
  }

  @Override
  public Map<String, List<String>> getRequestParamMap() {
    Map<String,String[]> rawMap = _request.getParameterMap();
    return getMapFromKeys(rawMap.keySet(), key -> List.of(rawMap.get(key)));
  }

  @Override
  public SessionProxy getSession() {
    return new HttpSessionProxy(_request.getSession());
  }

  @Override
  public ReadOnlyMap<String, Object> getAttributeMap() {
    Iterator<String> attributeNames = _request.getAttributeNames().asIterator();
    return new ReadOnlyHashMap<>(getMapFromKeys(toIterable(attributeNames), _request::getAttribute));
  }

  @Override
  public Object getAttribute(String name) {
    return _request.getAttribute(name);
  }

  @Override
  public void setAttribute(String name, Object value) {
    _request.setAttribute(name, value);
  }

  @Override
  public Object removeAttribute(String name) {
    Object obj = _request.getAttribute(name);
    _request.removeAttribute(name);
    return obj;
  }

  @Override
  public String getUserAgent() {
    return _request.getHeader("User-Agent");
  }

  @Override
  public String getReferrer() {
    return _request.getHeader("Referer");
  }

  @Override
  public String getHeader(String name) {
    return _request.getHeader(name);
  }

  @Override
  public String getCookieValue(String name) {
    Cookie[] cookies = _request.getCookies();
    return cookies == null ? null :
      Arrays.stream(cookies)
        .filter(c -> name.equals(c.getName()))
        .findAny()
        .map(c -> c.getValue())
        .orElse(null);
  }

  @Override
  public String getServerName() {
    return _request.getServerName();
  }

  @Override
  public String getRemoteHost() {
    return _request.getRemoteHost();
  }

  @Override
  public String getRemoteIpAddress() {
    return _request.getRemoteAddr();
  }

}
