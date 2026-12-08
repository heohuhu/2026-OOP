package Boundary;

/** 검색 결과 표시용 DTO. 원본 Entity.Video를 수정하거나 대체하지 않는다. */
public final class SearchResult {
    public enum Kind { VIDEO, CHANNEL }
    private final Kind kind;
    private final String title;
    private final String channel;

    public SearchResult(Kind kind, String title, String channel) {
        this.kind = java.util.Objects.requireNonNull(kind);
        this.title = java.util.Objects.requireNonNull(title);
        this.channel = java.util.Objects.requireNonNull(channel);
    }
    public Kind getKind() { return kind; }
    public String getTitle() { return title; }
    public String getChannel() { return channel; }
}
