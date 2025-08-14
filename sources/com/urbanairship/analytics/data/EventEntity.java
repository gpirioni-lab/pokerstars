package com.urbanairship.analytics.data;

import androidx.annotation.NonNull;
import androidx.core.util.c;
import com.urbanairship.analytics.Event;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonValue;
import java.nio.charset.StandardCharsets;

public class EventEntity {
    public JsonValue data;
    public String eventId;
    public int eventSize;

    /* renamed from: id  reason: collision with root package name */
    public int f36515id;
    public String sessionId;
    public String time;
    public String type;

    public static class EventIdAndData {
        public JsonValue data;
        public String eventId;

        /* renamed from: id  reason: collision with root package name */
        public int f36516id;

        public EventIdAndData(int i10, String str, JsonValue jsonValue) {
            this.f36516id = i10;
            this.eventId = str;
            this.data = jsonValue;
        }
    }

    EventEntity(String str, String str2, String str3, JsonValue jsonValue, String str4, int i10) {
        this.type = str;
        this.eventId = str2;
        this.time = str3;
        this.data = jsonValue;
        this.sessionId = str4;
        this.eventSize = i10;
    }

    public static EventEntity create(@NonNull Event event, @NonNull String str) throws JsonException {
        String createEventPayload = event.createEventPayload(str);
        return new EventEntity(event.getType(), event.getEventId(), event.getTime(), JsonValue.parseString(createEventPayload), str, createEventPayload.getBytes(StandardCharsets.UTF_8).length);
    }

    public boolean contentEquals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventEntity eventEntity = (EventEntity) obj;
        if (this.eventSize != eventEntity.eventSize || !c.a(this.type, eventEntity.type) || !c.a(this.eventId, eventEntity.eventId) || !c.a(this.time, eventEntity.time) || !c.a(this.data, eventEntity.data) || !c.a(this.sessionId, eventEntity.sessionId)) {
            return false;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventEntity eventEntity = (EventEntity) obj;
        if (this.f36515id != eventEntity.f36515id || this.eventSize != eventEntity.eventSize || !c.a(this.type, eventEntity.type) || !c.a(this.eventId, eventEntity.eventId) || !c.a(this.time, eventEntity.time) || !c.a(this.data, eventEntity.data) || !c.a(this.sessionId, eventEntity.sessionId)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return c.b(Integer.valueOf(this.f36515id), this.type, this.eventId, this.time, this.data, this.sessionId, Integer.valueOf(this.eventSize));
    }

    public String toString() {
        return "EventEntity{id=" + this.f36515id + ", type='" + this.type + '\'' + ", eventId='" + this.eventId + '\'' + ", time=" + this.time + ", data='" + this.data.toString() + '\'' + ", sessionId='" + this.sessionId + '\'' + ", eventSize=" + this.eventSize + '}';
    }
}
