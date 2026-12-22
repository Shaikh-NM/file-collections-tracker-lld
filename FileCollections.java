public class FileCollections{
    private final Map<String, FileMeta> files = new HashMap<>();
    static final class FileMeta{
        String fileName;
        int size;
        Set<String> collections = new HashSet<>();
    }

    private final Map<String, CollectionStats> statsMap = new HashMap<>();
    static final class CollectionStats{
        String name;
        long totalSize = 0;
        int fileCount = 0;
    }

    long totalFileSize = 0;

    public void addFile(String fileName, int fileSize, List<String> collections){}
    public int getTotalFileSize(){
        return (int)totalFileSize;
    }
    public List<String> getTopCollections(int strategy){
        
    }
}