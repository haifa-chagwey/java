package com.haifachagwey.component.service;

import com.haifachagwey.component.dao.MyDao;
import org.springframework.beans.factory.annotation.Autowired;
import com.haifachagwey.component.dao.ApplicationDao;
import java.util.List;

public class ApplicationService {

//    ApplicationService applicationService = new ApplicationService();
//    ApplicationDao applicationDao = new ApplicationDao();
//    applicationService.applicationDao = applicationDao
    @Autowired
    private ApplicationDao applicationDao;

    @Autowired
    private MyDao myDao;

    public double addGradeResultsForSingleClass(List<Double> numbers) {
        return applicationDao.addGradeResultsForSingleClass(numbers);
    }

    public double findGradePointAverage (List<Double> grades ) {
        return applicationDao.findGradePointAverage(grades);
    }

    public Object checkNull(Object obj) {
        return applicationDao.checkNull(obj);
    }

    // Getters & Setters

    public ApplicationDao getApplicationDao() {
        return this.applicationDao;
    }

    public void setApplicationDao(ApplicationDao applicationDao) {
        this.applicationDao = applicationDao;
    }

    public MyDao getMyDao() {
        return myDao;
    }

    public void setMyDao(MyDao myDao) {
        this.myDao = myDao;
    }
}
