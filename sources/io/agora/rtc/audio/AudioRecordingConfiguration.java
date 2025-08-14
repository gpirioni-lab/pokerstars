package io.agora.rtc.audio;

public class AudioRecordingConfiguration {
    public String filePath;
    public int recordingPosition;
    public int recordingQuality;
    public int recordingSampleRate;

    public AudioRecordingConfiguration() {
        this.recordingQuality = 1;
        this.recordingPosition = 0;
        this.recordingSampleRate = 32000;
    }

    public AudioRecordingConfiguration(String str, int i10, int i11, int i12) {
        this.filePath = str;
        this.recordingQuality = i10;
        this.recordingPosition = i11;
        this.recordingSampleRate = i12;
    }
}
