package Comparator;

import java.util.*;

class VersionComparator implements Comparator<Versions>{
    public int compare(Versions a,Versions b){
        String aArr[]=a.version.split("\\.");
        String bArr[]=b.version.split("\\.");




        int major=Integer.parseInt(aArr[0])-Integer.parseInt(bArr[0]);
        if(major!=0){
            return Integer.parseInt(aArr[0])-Integer.parseInt(bArr[0]);
        }
        int minor=Integer.parseInt(aArr[1])-Integer.parseInt(bArr[1]);
        if(minor!=0){
            return Integer.parseInt(aArr[1])-Integer.parseInt(bArr[1]);
        }
        int patch1=0;
        int patch2=0;
        if(aArr.length!=2){
            patch1=Integer.parseInt(aArr[2]);
        }
        if(bArr.length!=2){
            patch2=Integer.parseInt(bArr[2]);
        }
        int patch=patch1-patch2;
        if(patch!=0){
            return patch1-patch2;
        }

        return 0;
//        if(int(aArr[0])-int(bArr[0])==0){
//            if(int(aArr[1])-int(bArr[1])==0){
//                if(int(aArr[2])-int(bArr[2])==0){
//                    return 0;
//                }
//                else{
//                    return int(aArr[2])-int(bArr[2]);
//                }
//            }
//        }
    }
}
class Versions{
    @Override
    public String toString() {
        return "Versions{" +
                "version='" + version + '\'' +
                '}';
    }

    String version;

    public Versions(String version) {
        this.version = version;
    }
}
public class SoftwareVersion {
    public static void main(String[] args) {

        Versions v1=new Versions("1.2.10");
        Versions v2=new Versions("1.2.3");
        Versions v3=new Versions("2.0");
        Versions v4=new Versions("1.10.0");
        Versions v5=new Versions("1.2");

        List<Versions> softwareVersions=new ArrayList<>();
        softwareVersions.add(v1);
        softwareVersions.add(v2);
        softwareVersions.add(v3);
        softwareVersions.add(v4);
        softwareVersions.add(v5);
        Collections.sort(softwareVersions,new VersionComparator());
        for(Versions v:softwareVersions){
            System.out.println(v.toString());
        }



    }
}
