package edu.mce.mon.MobileStore.interfaces;

import edu.mce.mon.MobileStore.models.Mobile;
import java.util.List;

public interface MobileCRUD {
    int createMobile(Mobile mobile);
    List<Mobile> readMobiles();
    Mobile readMobile(Long id);
    int updateMobiles(Mobile mobile);
    int deleteMobiles(Long id);
}
