package service;

public class Photo {
    private String fileType;
    private String path;
    private int sizeKb;

    public Photo(String fileType, String path, int sizeKb) {
        this.fileType = fileType;
        this.path = path;
        this.sizeKb = sizeKb;
    }

    public String getFileType() { return fileType; }
    public String getPath() { return path; }
    public int getSizeKb() { return sizeKb; }
}

