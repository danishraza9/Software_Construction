public class Task1 {
    public static void main(String[] args) {
        CloudHostingProvider amazon = new Daraz();
        CloudStorageProvider dropbox = new Dropbox();

        amazon.createServer("us-west-1");
        amazon.listServers("us-west-1");
        System.out.println(((CDNProvider) amazon).getCDNAddress());

        dropbox.storeFile("photo.jpg");
        System.out.println(dropbox.getFile("photo.jpg"));
    }
}

interface CloudHostingProvider {
    void createServer(String region);
    void listServers(String region);
}

interface CDNProvider {
    String getCDNAddress();
}

interface CloudStorageProvider {
    void storeFile(String name);
    String getFile(String name);
}

class Daraz implements CloudHostingProvider, CDNProvider, CloudStorageProvider {
    public void createServer(String region) {
        System.out.println("Daraz: creating server in " + region);
    }

    public void listServers(String region) {
        System.out.println("Daraz: servers in " + region + " -> [ec2-1, ec2-2]");
    }

    public String getCDNAddress() {
        return "www.daraz.com";
    }

    public void storeFile(String name) {
        System.out.println("Daraz storing file: " + name);
    }

    public String getFile(String name) {
        return "[Daraz file: " + name + "]";
    }
}

class Dropbox implements CloudStorageProvider {
    public void storeFile(String name) {
        System.out.println("Dropbox storing file: " + name);
    }

    public String getFile(String name) {
        return "[Dropbox file: " + name + "]";
    }
}
