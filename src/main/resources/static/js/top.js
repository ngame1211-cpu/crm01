// top.html
document.addEventListener("DOMContentLoaded", function() {
	// 상단 : 회사분류별 조회
	const s_category = document.getElementById("s-category");
	s_category.addEventListener("change", function(e) {
		let s_value = e.currentTarget.value;
		console.log(s_value);
		location.href = "/CarSale/cars/state?state=category&keyword=" + s_value;
	});
	
	// 상단 : 연류타입별 조회
	const s_fuelType = document.getElementById("s-fuelType");
	s_category.addEventListener("change", function(e) {
		let s_value = e.currentTarget.value;
		console.log(s_value);
		location.href = "/CarSale/cars/state?state=category&keyword=" + s_value;
	});
	
	// 상단 : 제조회사별 조회
	const s_company = document.getElementById("s-carCompany");
	s_bookCondition.addEventListener("change", function(e) {
		let s_value = e.currentTarget.value;
		console.log(s_value);
		location.href = "/CarSale/cars/state?state=carCompany&keyword=" + s_value;
	});
	
	// 메뉴 변경
	const menu_img = document.getElementById("menu-img");
	menu_img.addEventListener("mouseover", function(e) {
		menu_img.src = "/CarSale/icons/menu2.png";
	})
	menu_img.addEventListener("mouseout", function(e) {
		menu_img.src = "/CarSale/icons/menu1.png";
	});
});


