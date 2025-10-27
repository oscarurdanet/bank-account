package org.test.project.bankaccount.bdd;

import java.util.HashMap;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.test.project.bankaccount.infrastructure.entity.IdentifiableEntity;

@Component
public class TestContext {

  private final Map<String, IdentifiableEntity> entitiesByName = new HashMap<>();

  @Setter @Getter private ResponseEntity<?> lastResponse;

  public void putEntity(String name, IdentifiableEntity entity) {
    if (entitiesByName.containsKey(name)) {
      throw new IllegalArgumentException(
          "Entity with name " + name + " already exists in the context.");
    }
    if (entitiesByName.containsValue(entity)) {
      throw new IllegalArgumentException("Entity " + entity + " already exists in the context.");
    }
    entitiesByName.put(name, entity);
  }

  public IdentifiableEntity getEntityByName(String name) {
    if (!entitiesByName.containsKey(name)) {
      throw new IllegalArgumentException(
          "Entity with name " + name + " does not exist in the context.");
    }
    return entitiesByName.get(name);
  }

  public void clean() {
    entitiesByName.clear();
    lastResponse = null;
  }
}
