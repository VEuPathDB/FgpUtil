package org.gusdb.fgputil.db.pool;

import java.sql.SQLException;

public class ConnectionAcquisitionException extends RuntimeException {

  private final String _dbName;

  public ConnectionAcquisitionException(String dbName, int maxSize, SQLException e) {
    super("Pool for database " + dbName + " was unable to provide requested " +
        "connection before timeout (max_size=" + maxSize + ").", e);
    _dbName = dbName;
  }

  public String getDbName() {
    return _dbName;
  }

}
