package com.google.android.exoplayer2.offline;

@Deprecated
public interface DownloaderFactory {
    Downloader createDownloader(DownloadRequest downloadRequest);
}
