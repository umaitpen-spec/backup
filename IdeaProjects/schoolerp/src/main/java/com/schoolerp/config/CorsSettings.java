package com.schoolerp.config;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CorsSettings {

    private List<String> allowedOrigins = new ArrayList<>();
}
