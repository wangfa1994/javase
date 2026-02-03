package com.wf.a15输入输出.a01;

import java.io.File;
import java.io.IOException;

// File类的使用
public class FileTest {

    /*
    *
    * 1. 访问文件名相关方法
    * 2.
    * */

    public static void main(String[] args) throws IOException {
        System.out.println("当前目录:"+System.getProperty("user.dir")); // Paths.get("").toAbsolutePath().toString()


        System.out.println("1.访问文件名相关方法========================");
        // 以当前路径来创建一个File对象 ，表示的是当前目录不是文件哦
        File file = new File(".");
        // 直接获取文件名，输出一点
        System.out.println("返回此File对象所表示的文件名或路径名,如果是路径，则返回最后一级子路径名："+file.getName());
        System.out.println("返回此File对象所对应的路径名: "+file.getPath());
        System.out.println("返回此File对象的绝对路径，返回的File对象："+file.getAbsoluteFile());
        System.out.println("返回此File对象所对应的绝对路径名: "+file.getAbsolutePath());
        // 获取相对路径的父路径可能出错，输出null ,三个方法 getAbsoluteFile()，getParent(), file.getAbsoluteFile().getParent() 因为该方法返回将File对象所对应的目录名、文件名里最后一个子目录名、子文件名删除后的结果
        System.out.println("返回此File对象所对应目录（最后一级子目录）的父目录名: "+file.getParent());
        System.out.println("重命名此File对象所对应的文件或目录，如果重命名成功，则返回true；否则返回false: "+file.renameTo(new File("dest")));
        System.out.println("获取上一级路径: "+file.getAbsoluteFile().getParent());
        System.out.println("访问文件名相关方法========================");

        System.out.println("2.文件检测相关========================");
        System.out.println("判断File对象所对应的文件或目录是否存在："+file.exists());
        System.out.println("判断File对象所对应的文件或目录是否可写："+file.canWrite());
        System.out.println("判断File对象所对应的文件或目录是否可读："+file.canRead());
        System.out.println("判断File对象对应的是文件而不是目录："+file.isFile());
        System.out.println("判断File对象对应的是目录而不是文件："+file.isDirectory());
        System.out.println("判断File对象所对应的文件或目录是否是绝对路径："+file.isAbsolute()); //该方法消除了不同平台的差异，可以直接判断File对象是否为绝对路径。在UNIX/Linux/BSD等系统上，如果路径名开头是一条斜线（/），则表明该File对象对应一个绝对路径；在Windows等系统上，如果路径开头是盘符，则说明它是一个绝对路径
        System.out.println("文件检测相关========================");

        System.out.println("3.获取常规文件信息========================");
        System.out.println("返回文件的最后修改时间: "+file.lastModified());
        System.out.println("返回文件内容的长度: "+file.length());
        System.out.println("获取常规文件信息========================");


        System.out.println("4.文件操作相关方法========================");
        File tempFile = new File("tempFile.txt");
        System.out.println("当此File对象所对应的文件不存在时，进行新建改File对象指定的新文件，创建成功返回ture,否则false："+tempFile.createNewFile());
        System.out.println("删除File对象对应的文件或路径："+tempFile.delete());

        // 在当前路径下创建一个临时文件  在directory所指定的目录中创建一个临时的空文件，使用给定前缀、系统生成的随机数和给定后缀作为文件名。这是一个静态方法，可以直接通过File类来调用
        File tmpFile = File.createTempFile("aaa", ".txt", file);
        // 指定当JVM退出时删除该文件
        tmpFile.deleteOnExit();


        // 在默认的临时文件目录中创建一个临时的空文件，使用给定前缀、系统生成的随机数和给定后缀作为文件名 通过System.getProperty("java.io.tmpdir")得到临时文件目录
        File tmpFile1 = File.createTempFile("aaa", ".txt");// prefix参数必须至少是3字节长。建议前缀使用一个短的、有意义的字符串suffix参数可以为null，在这种情况下，将使用默认的后缀“.tmp”

        System.out.println("文件操作相关方法========================");

        System.out.println("5.目录相关操作的方法========================");
        File fileDir = new File("./fengkuangjava6/fileDir");
        System.out.println("试图创建一个File对象所对应的目录创建成功返回true否则返回false："+fileDir.mkdir());// 调用该方法是File对象必须对应一个路径，而不是一个文件
        File fileDirFile = new File("./fengkuangjava6/fileDir/aaa.txt"); // 当前目录下再创建目录，这个是相对路径
        fileDirFile.createNewFile();
        String[] list = fileDir.list(); // 列出File对象的所有子文件名和路径名返回String数组
        File[] files = fileDir.listFiles(); //列出File对象的所有子文件和路径，返回File数组

        System.out.println("目录相关操作的方法========================");



        // 以系统当前时间作为新文件名来创建新文件
        File newFile = new File(System.currentTimeMillis() + "");
        System.out.println("newFile对象是否存在：" + newFile.exists());
        // 以指定newFile对象来创建一个文件
        newFile.createNewFile();
        // 以newFile对象来创建一个目录，因为newFile已经存在，
        // 所以下面方法返回false，即无法创建该目录
        newFile.mkdir();
        // 使用list()方法来列出当前路径下的所有文件和路径
        String[] fileList = file.list();
        System.out.println("====当前路径下所有文件和路径如下====");
        for (String fileName : fileList) {
            System.out.println(fileName);
        }
        // listRoots()静态方法列出所有的磁盘根路径。 一个静态方法，可以直接通过File类来调用
        File[] roots = File.listRoots();
        System.out.println("====系统所有根路径如下====");
        for (File root : roots) {
            System.out.println(root);
        }
    }
}
