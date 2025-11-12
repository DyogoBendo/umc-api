package br.unioeste.umc.utils;

import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

public class HttpUtils {
    public static URI getCreatedPath(UriComponentsBuilder uriBuilder, Object... pathSegments){
        StringBuilder pathBuilder = new StringBuilder();

        for (Object segment : pathSegments) {
            pathBuilder.append("/");
            pathBuilder.append(segment);
        }

        return uriBuilder.path(pathBuilder.toString()).build().toUri();
    }

}
