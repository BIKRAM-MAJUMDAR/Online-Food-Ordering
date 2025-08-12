package com.bikram.request;

import lombok.Data;

import java.util.List;
@Data
public class AddCartItemRequest {

    private Long footId;
    private int quantity;
    private List<String> ingredients;
}
