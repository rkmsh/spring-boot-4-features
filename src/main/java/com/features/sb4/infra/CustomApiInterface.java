package com.features.sb4.infra;

import com.features.sb4.exceptions.CustomClientApiException;
import org.jspecify.annotations.Nullable;

public interface CustomApiInterface {
    String getObjects() throws CustomClientApiException;

    String getObjectById(String id) throws CustomClientApiException;

    @Nullable String getMetaTag(String tag);
}
