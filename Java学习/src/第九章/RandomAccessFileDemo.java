package 第九章;

import java.io.RandomAccessFile;

public class RandomAccessFileDemo {
	public static void main(String[] args) {
		String filepath = "桌面";
		try {
			//创建一个可读可写的随机访问文件对象
			RandomAccessFile raf = new RandomAccessFile(filepath,"rw");
			//写入数据
			String content = "Java";
			//写入四个字符
			raf.writeChars(content);
			long numlong = 2026L;
			raf.writeLong(numlong);
			float numfloat = 3.14f;
			raf.writeFloat(numfloat);
			System.out.println("=======数据全部写入完========");
			//重置指针到起始位置
			raf.seek(0);
			StringBuilder strbuf = new StringBuilder();
			for (int i=0; i<4; i++) {
				strbuf.append(raf.readChar());
			}
			String readstr = strbuf.toString();
			Long readlong = raf.readLong();
			Float readfloat = raf.readFloat();
			System.out.print(readstr);
			System.out.print(readlong);
			System.out.print(readfloat);
			raf.close();
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
