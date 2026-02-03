package com.wf.a15输入输出.a10nio2;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.*;
import java.util.Date;
import java.util.List;


/*
* Java 7的NIO.2在java.nio.file.attribute包下提供了大量的工具类，通过这些工具类，开发者可以非常简单地读取、修改文件属性
*  XxxAttributeView：代表某种文件属性的“视图”。
*
* XxxAttributes：代表某种文件属性的“集合”，程序一般通过XxxAttributeView对象来获取XxxAttributes
*
* FileAttributeView是其他XxxAttributeView的父接口
*
* */

public class AttributeViewTest {

    public static void main(String[] args)
            throws Exception {
        // 获取将要操作的文件
        Path testPath = Paths.get("./fengkuangjava6/attributeViewTest.txt");

        // 获取访问基本属性的BasicFileAttributeView
        BasicFileAttributeView basicView = Files.getFileAttributeView(testPath, BasicFileAttributeView.class);
        // 获取访问基本属性的BasicFileAttributes
        BasicFileAttributes basicAttribs = basicView.readAttributes();
        // 访问文件的基本属性
        System.out.println("创建时间：" + new Date(basicAttribs.creationTime().toMillis()));
        System.out.println("最后访问时间：" + new Date(basicAttribs.lastAccessTime().toMillis()));
        System.out.println("最后修改时间：" + new Date(basicAttribs.lastModifiedTime().toMillis()));
        System.out.println("文件大小：" + basicAttribs.size());

        // 获取访问文件属主信息的FileOwnerAttributeView
        FileOwnerAttributeView ownerView = Files.getFileAttributeView(testPath, FileOwnerAttributeView.class);
        // 获取该文件所属的用户
        System.out.println(ownerView.getOwner());

        // 获取系统中guest对应的用户
        UserPrincipal user = FileSystems.getDefault().getUserPrincipalLookupService().lookupPrincipalByName("guest");
        // 修改用户
        ownerView.setOwner(user);

        // 获取访问自定义属性的FileOwnerAttributeView
        UserDefinedFileAttributeView userView = Files.getFileAttributeView(testPath, UserDefinedFileAttributeView.class);
        List<String> attrNames = userView.list();
        // 遍历所有的自定义属性
        for (String name : attrNames) {
            ByteBuffer buf = ByteBuffer.allocate(userView.size(name));
            userView.read(name, buf);
            buf.flip();
            String value = Charset.defaultCharset().decode(buf).toString();
            System.out.println(name + "--->" + value);
        }
        // 添加一个自定义属性
        // 获取访问DOS属性的DosFileAttributeView
        DosFileAttributeView dosView1 = Files.getFileAttributeView(testPath, DosFileAttributeView.class);
        // 将文件设置隐藏、只读 ,第二次执行的时候打开，不然处理不了
        dosView1.setHidden(false);
        dosView1.setReadOnly(false);

        userView.write("发行者", Charset.defaultCharset().encode("疯狂Java联盟66"));

        // 获取访问DOS属性的DosFileAttributeView
        DosFileAttributeView dosView = Files.getFileAttributeView(testPath
                , DosFileAttributeView.class);
        // 将文件设置隐藏、只读 ,第二次执行的时候打开，不然处理不了
        dosView.setHidden(true);
        dosView.setReadOnly(true);
    }

    /*
    *  AclFileAttributeView： 通过AclFileAttributeView，开发者可以为特定文件设置ACL（Access Control List）及文件所有者属性。它的getAcl()方法返回List<AclEntry>对象，该返回值代表了该文件的权限集。通过setAcl（List）方法可以修改该文件的ACL。
    *
    *  BasicFileAttributeView： 它可以获取或修改文件的基本属性，包括文件的最后修改时间、最后访问时间、创建时间、大小、是否为目录、是否为符号链接等。它的readAttributes()方法返回一个BasicFileAttributes对象 ，对文件夹基本属性的修改是通过BasicFileAttributes对象完成的
    *
    * DosFileAttributeView： 它主要用于获取或修改文件DOS相关属性，比如文件是否只读、是否隐藏、是否为系统文件、是否是存档文件等。它的readAttributes()方法返回一个DosFileAttributes对象，对这些属性的修改其实是由DosFileAttributes对象来完成的
    *
    * FileOwnerAttributeView： 它主要用于获取或修改文件的所有者。它的getOwner()方法返回一个UserPrincipal对象来代表文件所有者；也可调用setOwner（UserPrincipal owner）方法来改变文件的所有者
    *
    * PosixFileAttributeView:  它主要用于获取或修改POSIX（Portable Operating System Interface of INIX）属性，它的readAttributes()方法返回一个PosixFileAttributes对象，该对象可用于获取或修改文件的所有者、组所有者、访问权限信息（就是UNIX的chmod命令负责干的事情）。这个View只在UNIX、Linux等系统上有用
    *
    * UserDefinedFileAttributeView： 它可以让开发者为文件设置一些自定义属性
    *
    * */
}
