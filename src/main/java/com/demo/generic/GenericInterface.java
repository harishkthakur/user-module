package com.demo.generic;

import java.util.List;

public interface GenericInterface<T, R, U, ID, AD> {

	public <T> R save(T req);

	public <U> R update(U req);

	public <U> R getById(ID id);

	public <ID> ID delete(ID id);

	public <U> List<R> getAll(AD req);

}
