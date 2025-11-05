package com.example.solid.repository;

import java.util.Optional;

public interface Readable<T, ID> {
    Optional<T> getById(ID id);
}


