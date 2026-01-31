package com.credentek.fantailp.common;

import java.util.Map;

import org.springframework.stereotype.Component;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.contrib.json.classic.JsonLayout;

@Component
public class CustomJsonLayout extends JsonLayout {
    @Override
    protected void addCustomDataToJsonMap( Map<String, Object> map,ILoggingEvent event) {
        super.addCustomDataToJsonMap(map,event);
        map.put("lineNumber", event.getCallerData()[0].getLineNumber());
    }
}

