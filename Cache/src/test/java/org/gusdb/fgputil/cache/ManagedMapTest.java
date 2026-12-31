package org.gusdb.fgputil.cache;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class ManagedMapTest {

  @Test
  public void clearRemovesAllEntriesAndAllowsReuse() {
    ManagedMap<Integer,String> map = new ManagedMap<>(3, 1);
    map.put(1, "one");
    map.put(2, "two");
    assertTrue(map.containsKey(1));

    map.clear();

    assertEquals(0, map.size());
    assertTrue(map.isEmpty());
    assertFalse(map.containsKey(1));
    assertNull(map.get(2));

    map.clear();
    map.put(1, "replacement");
    assertEquals(1, map.size());
    assertEquals("replacement", map.get(1));
    assertEquals(3, map.getCapacity());
    assertEquals(1, map.getNumToTrimOnCapacity());
  }
}
