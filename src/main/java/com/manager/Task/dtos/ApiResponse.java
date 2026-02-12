package com.manager.Task.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
public class ApiResponse<T> {
	private boolean success;
	private List<String> errors;
	private T data;
}
