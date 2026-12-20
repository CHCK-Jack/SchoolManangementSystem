package 第七章泛型;

public class Pet<T> {		
	private T petInfor;
		
	public Pet(T petInfor) {
		this.petInfor = petInfor;
	}	
	public T getPetInfor() {
		return this.petInfor;
	}
	

	public static void main(String[] args) {
		Pet<String> namePet = new Pet<>("旺财");
		Pet<String> typePet = new Pet<>("金毛犬");
		Pet<Integer> agePet = new Pet<>(3);
		System.out.println("宠物名称:"+namePet.getPetInfor());
		System.out.println("宠物类型:"+typePet.getPetInfor());
		System.out.println("宠物年龄:"+agePet.getPetInfor());
	}
	
}
