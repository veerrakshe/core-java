package CompanyMgtSystem;

import java.util.ArrayList;
import java.util.List;

public class CompanyDetails {
	public List<List<List<List<String>>>> getData() {
		List<String> name1 = new ArrayList<String>();
		name1.add("ABC");
		name1.add("DEF");
		name1.add("GHI");

		List<String> name2 = new ArrayList<String>();
		name2.add("JKL");
		name2.add("MNO");
		name2.add("PQR");

		List<String> name3 = new ArrayList<String>();
		name3.add("STU");
		name3.add("VWX");
		name3.add("YZA");

		List<List<String>> QA = new ArrayList<List<String>>();
		QA.add(name1);
		QA.add(name2);
		QA.add(name3);

		List<String> name4 = new ArrayList<String>();
		name4.add("ABC");
		name4.add("DEF");
		name4.add("GHI");

		List<String> name5 = new ArrayList<String>();
		name5.add("JKL");
		name5.add("MNO");
		name5.add("PQR");

		List<String> name6 = new ArrayList<String>();
		name6.add("STU");
		name6.add("VWX");
		name6.add("YZA");

		List<List<String>> PROD = new ArrayList<List<String>>();
		PROD.add(name4);
		PROD.add(name5);
		PROD.add(name6);

		List<String> name7 = new ArrayList<String>();
		name7.add("ABC");
		name7.add("DEF");
		name7.add("GHI");

		List<String> name8 = new ArrayList<String>();
		name8.add("JKL");
		name8.add("MNO");
		name8.add("PQR");

		List<String> name9 = new ArrayList<String>();
		name9.add("STU");
		name9.add("VWX");
		name9.add("YZA");

		List<List<String>> DEV = new ArrayList<List<String>>();
		DEV.add(name7);
		DEV.add(name8);
		DEV.add(name9);

		List<List<List<String>>> TCS = new ArrayList<List<List<String>>>();
		TCS.add(QA);
		TCS.add(PROD);
		TCS.add(DEV);

		List<String> name10 = new ArrayList<String>();
		name10.add("ABC");
		name10.add("DEF");
		name10.add("GHI");

		List<String> name11 = new ArrayList<String>();
		name11.add("JKL");
		name11.add("MNO");
		name11.add("PQR");

		List<String> name12 = new ArrayList<String>();
		name12.add("STU");
		name12.add("VWX");
		name12.add("YZA");

		List<List<String>> QA1 = new ArrayList<List<String>>();
		QA1.add(name10);
		QA1.add(name11);
		QA1.add(name12);

		List<String> name13 = new ArrayList<String>();
		name13.add("ABC");
		name13.add("DEF");
		name13.add("GHI");

		List<String> name14 = new ArrayList<String>();
		name14.add("JKL");
		name14.add("MNO");
		name14.add("PQR");

		List<String> name15 = new ArrayList<String>();
		name15.add("STU");
		name15.add("VWX");
		name15.add("YZA");

		List<List<String>> PROD1 = new ArrayList<List<String>>();
		PROD1.add(name13);
		PROD1.add(name14);
		PROD1.add(name15);

		List<String> name16 = new ArrayList<String>();
		name16.add("ABC");
		name16.add("DEF");
		name16.add("GHI");

		List<String> name17 = new ArrayList<String>();
		name17.add("JKL");
		name17.add("MNO");
		name17.add("PQR");

		List<String> name18 = new ArrayList<String>();
		name18.add("STU");
		name18.add("VWX");
		name18.add("YZA");

		List<List<String>> DEV1 = new ArrayList<List<String>>();
		DEV1.add(name16);
		DEV1.add(name17);
		DEV1.add(name18);

		List<List<List<String>>> INFOSYS = new ArrayList<List<List<String>>>();
		INFOSYS.add(QA1);
		INFOSYS.add(PROD1);
		INFOSYS.add(DEV1);

		List<String> name19 = new ArrayList<String>();
		name19.add("ABC");
		name19.add("DEF");
		name19.add("GHI");

		List<String> name20 = new ArrayList<String>();
		name20.add("JKL");
		name20.add("MNO");
		name20.add("PQR");

		List<String> name21 = new ArrayList<String>();
		name21.add("STU");
		name21.add("VWX");
		name21.add("YZA");

		List<List<String>> QA2 = new ArrayList<List<String>>();
		QA2.add(name19);
		QA2.add(name20);
		QA2.add(name21);

		List<String> name22 = new ArrayList<String>();
		name22.add("ABC");
		name22.add("DEF");
		name22.add("GHI");

		List<String> name23 = new ArrayList<String>();
		name23.add("JKL");
		name23.add("MNO");
		name23.add("PQR");

		List<String> name24 = new ArrayList<String>();
		name24.add("STU");
		name24.add("VWX");
		name24.add("YZA");

		List<List<String>> PROD2 = new ArrayList<List<String>>();
		PROD2.add(name22);
		PROD2.add(name23);
		PROD2.add(name24);

		List<String> name25 = new ArrayList<String>();
		name25.add("ABC");
		name25.add("DEF");
		name25.add("GHI");

		List<String> name26 = new ArrayList<String>();
		name26.add("JKL");
		name26.add("MNO");
		name26.add("PQR");

		List<String> name27 = new ArrayList<String>();
		name27.add("STU");
		name27.add("VWX");
		name27.add("YZA");

		List<List<String>> DEV2 = new ArrayList<List<String>>();
		DEV2.add(name25);
		DEV2.add(name26);
		DEV2.add(name27);

		List<List<List<String>>> WIPRO = new ArrayList<List<List<String>>>();
		WIPRO.add(QA2);
		WIPRO.add(PROD2);
		WIPRO.add(DEV2);

		List<List<List<List<String>>>> COMPANIES = new ArrayList<List<List<List<String>>>>();
		COMPANIES.add(TCS);
		COMPANIES.add(INFOSYS);
		COMPANIES.add(WIPRO);

		return COMPANIES;
	}
}
