package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.opestatinfochg;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.common.OpeChgUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[奣 梫] 拁揹抮寁應忣曬庢摼張棟傪幚峴偡傞僋儔僗偱偡丅</p>
 * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
 * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
 * <p>[娐 嫬] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[棜 楌] 2007/11/20 v3_1-437 怴婯丅</p>
 * <p>[棜 楌] 2008/01/29 STEP3-1(Mantis0000385) 巇條曄峏丅</p>
 * <p>[棜 楌] 2008/09/03 屘忈娗棟ID:0000532 懳墳丅</p>
 * <p>Copyright(c) 2007,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/11/20 栰嶈 孾巎 弶斉
 * @author 2008/01/29 栰嶈 孾巎 STEP3-1(Mantis0000385) 巇條曄峏
 * @author 2008/09/03 尨岥 夒懃 屘忈娗棟ID:0000532 懳墳
 */
final class BatteryInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 棜楌忣曬奿擺曄悢偱偡丅
     */
    private static final String rcsid = "$Id: BatteryInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 幚峴婡擻柤偱偡丅
     */
    private static final String FUNCTION_NAME = "拁揹抮寁應忣曬庢摼張棟";

    /**
     * 庢摼擔帪偱偡丅
     */
    private String syuMdt = null;

    /**
     * CH斣崋偱偡丅
     */
    private int chNo = NullValueConstants.INT_NULL;

    /**
     * 拁揹抮寁應忣曬嶕堷搊榐忣曬奿擺僆僽僕僃僋僩偱偡丅
     */
    private HashMap battIdxEntMap = new HashMap();

    /**
     * 張棟嵪恌抐撪梕僐乕僪偺儕僗僩偱偡丅
     */
    private ArrayList naiyoCdList = null;

    /**
     * 張棟嵪恌抐寁應僐乕僪偺儕僗僩偱偡丅
     */
    private ArrayList keisokuCdList = null;

    /**
     * 張棟嵪恌抐寁應僐乕僪偺擔晅奿擺僆僽僕僃僋僩偱偡丅
     */
    private HashMap keisokuCdMdtMap = null;

    /**
     * 僨僶僢僌儘僌偺弌椡傪峴偆偨傔偺 MessageHandlingHelper 偱偡丅
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BatteryInfoGetBC.class);

    /**
     * <p>[奣 梫] 僐儞僗僩儔僋僞偱偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * @param context 嫟桳僆僽僕僃僋僩奿擺僆僽僕僃僋僩
     */
    public BatteryInfoGetBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[奣 梫] 拁揹抮寁應忣曬庢摼張棟傪幚峴偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * @param context 嫟桳僆僽僕僃僋僩奿擺僆僽僕僃僋僩
     * @throws BusinessComponentException 弶婜張棟幚峴偵幐攕偟偨応崌
     * @throws EscapeBusinessComponentException 弶婜張棟幚峴偵幐攕偟偨応崌
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 塣揮忬懺忣曬侾傛傝拁揹抮寁應忣曬嶕堷丄拁揹抮寁應忣曬婰榐傪曇廤偡傞
        BatteryInfoGetBO battBO = (BatteryInfoGetBO)context.get(BatteryInfoGetBO.PARAM_KEY);
        String ope1 = battBO.getOpe1();

        // 宍幃1񑓛�5偺傒張棟偡傞乮宍幃6偼慜抜奒偱宍幃2񑧉偵暘妱偝傟傞乯
        int format = Integer.parseInt(ope1.substring(0, 1));
        switch (format) {
            case 1:
                format1(battBO);
                break;
            case 2:
                format2(battBO);
                break;
            case 3:
                // falls through
            case 5:
                format3or5(battBO, format);
                break;
            default :
        }

        context.put(BattInfoIdxEntryBO.MAP_KEY, battIdxEntMap);
        OpeChgUtil.writeDebugLog(MHH, "拁揹抮寁應忣曬: 庢摼擔帪=" + syuMdt + ", CH斣崋=" + chNo
                + ", {" + battIdxEntMap.get(Integer.toString(chNo)) + "}");
    }

    /**
     * <p>[奣 梫] 宍幃1傪張棟偟傑偡丅 </p>
     * <p>[徻 嵶] 庢摼擔帪傪庢摼偟傑偡丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * @param battBO 拁揹抮寁應忣曬庢摼忣曬
     */
    private void format1(BatteryInfoGetBO battBO) {
        // STEP3-1巇條曄峏懳墳 曄峏奐巒(Mantis0000385)
        //syuMdt = battBO.getSyuMdt();
        if (syuMdt == null) {
            syuMdt = battBO.getSyuMdt();
        }
        // STEP3-1巇條曄峏懳墳 曄峏廔椆(Mantis0000385)
    }

    /**
     * <p>[奣 梫] 宍幃2傪張棟偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * @param battBO 拁揹抮寁應忣曬庢摼忣曬
     */
    private void format2(BatteryInfoGetBO battBO) {
        int infoNum = battBO.getSindanNaiyoCd();
        if (50 <= infoNum && infoNum <= 73) {
            // 崁斣a:CH斣崋庢摼
            chNo = infoNum - 49;
            createBattIdxEntBO();
            keisokuCdList = new ArrayList();
            naiyoCdList = new ArrayList();
            keisokuCdMdtMap = new HashMap();
        } else if (380 <= infoNum && infoNum <= 403) {
            // 崁斣a:CH斣崋庢摼
            chNo = infoNum - 379;
            createBattIdxEntBO();
            keisokuCdList = new ArrayList();
            naiyoCdList = new ArrayList();
            keisokuCdMdtMap = new HashMap();
        } else if (410 <= infoNum && infoNum <= 433) {
            // 崁斣a:CH斣崋庢摼
            chNo = infoNum - 409;
            createBattIdxEntBO();
            keisokuCdList = new ArrayList();
            naiyoCdList = new ArrayList();
            keisokuCdMdtMap = new HashMap();
        }

        if (chNo != NullValueConstants.INT_NULL) {
            if (naiyoCdList.contains(battBO.getOpe1())) {
                OpeChgUtil.writeDebugLog(MHH, "張棟嵪恌抐撪梕CD 塣揮忬懺1=" + battBO.getOpe1());
                return;
            }
            naiyoCdList.add(battBO.getOpe1());
            // CH斣崋偑愝掕偝傟偰偄傞応崌偺傒張棟偡傞
            if (infoNum == 81) {
                // 崁斣b丗拁揹抮寁應忣曬嶕堷丄拁揹抮寁應忣曬婰榐曇廤
                editBattInfoIdxEntry(battBO, BattInfoIdxEntryBO.BMUCONNECTERROR);
                editBattInfoEntryNull();
            } else if (220 <= infoNum && infoNum <= 249) {
                // 崁斣e:拁揹抮寁應忣曬嶕堷丄拁揹抮寁應忣曬婰榐曇廤
                int cell = infoNum - 219;
                editBattInfoIdxEntry(battBO, BattInfoIdxEntryBO.NORMAL);
                editBattInfoEntry(cell, BattInfoEntryBO.NGFLG_FLOAT_LOWVOLT);
            } else if (260 <= infoNum && infoNum <= 289) {
                // 崁斣f:拁揹抮寁應忣曬嶕堷丄拁揹抮寁應忣曬婰榐曇廤
                int cell = infoNum - 259;
                editBattInfoIdxEntry(battBO, BattInfoIdxEntryBO.NORMAL);
                editBattInfoEntry(cell, BattInfoEntryBO.NGFLG_FLOAT_HIGHVOLT);
            } else if (300 <= infoNum && infoNum <= 329) {
                // 崁斣g:拁揹抮寁應忣曬嶕堷丄拁揹抮寁應忣曬婰榐曇廤
                int cell = infoNum - 299;
                editBattInfoIdxEntry(battBO, BattInfoIdxEntryBO.NORMAL);
                editBattInfoEntry(cell, BattInfoEntryBO.NGFLG_DISCHARGE_LOWVOLT);
            } else if (160 <= infoNum && infoNum <= 164) {
                // 崁斣h:拁揹抮寁應忣曬嶕堷曇廤
                // STEP3-1巇條曄峏懳墳 曄峏奐巒(Mantis0000385)
                //BattInfoIdxEntryBO battIdxEntBO =  (BattInfoIdxEntryBO)battIdxEntMap.get(Integer.toString(chNo));
                //editBattInfoIdxEntry(battBO, battIdxEntBO.getSyuKekka() + BattInfoIdxEntryBO.SYUKEKKA[infoNum - 160]);
                editBattInfoIdxEntry(battBO, BattInfoIdxEntryBO.SYUKEKKA[infoNum - 160]);
                // STEP3-1巇條曄峏懳墳 曄峏廔椆(Mantis0000385)
            }
        } else {
            // CH斣崋偑愝掕偝傟偰偄側偄応崌
            OpeChgUtil.writeDebugLog(MHH, "CH斣崋枹愝掕");
        }
    }

    /**
     * <p>[奣 梫] 宍幃3傑偨偼宍幃5傪張棟偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * @param battBO 拁揹抮寁應忣曬庢摼忣曬
     * @param format 宍幃
     */
    private void format3or5(BatteryInfoGetBO battBO, int format) {

        if (chNo != NullValueConstants.INT_NULL) {
            String ope1 = battBO.getOpe1();
            String keisokuCd = ope1.substring(2, 4);
            int sindanKeisokuCd = Integer.parseInt(keisokuCd);
            String sindanKeisokuti = ope1.substring(4, 10).trim();

            String sindanKeisokuTani = battBO.getSindanKeisokuTani();

            if (keisokuCdList.contains(keisokuCd)) {
                if (format == 3) {
                    OpeChgUtil.writeDebugLog(MHH, "張棟嵪恌抐寁應CD 塣揮忬懺1=" + ope1);
                    return;
                }
                if (format == 5) {
                    String procMdt = ope1.substring(10, 20);
                    Object keisokuCdObj = keisokuCdMdtMap.get(keisokuCd);
                    if (keisokuCdObj != null && ((String)keisokuCdObj).compareTo(procMdt) > 0) {
                        OpeChgUtil.writeDebugLog(MHH, "張棟嵪恌抐寁應CD 塣揮忬懺1=" + ope1);
                        return;
                    }
                    keisokuCdMdtMap.put(keisokuCd, procMdt);
                }
            }
            keisokuCdList.add(keisokuCd);

            if (sindanKeisokuCd == 1) {
                // 崁斣a:拁揹抮寁應忣曬嶕堷曇廤
                // STEP3-1巇條曄峏懳墳 曄峏峴(Mantis0000385)
                //editBattInfoIdxEntry(battBO, BattInfoIdxEntryBO.NORMAL, sindanKeisokuti);
                editBattInfoIdxEntry(battBO, sindanKeisokuti);
            } else if (11 <= sindanKeisokuCd && sindanKeisokuCd <= 40) {
                // 崁斣b:拁揹抮寁應忣曬嶕堷丄拁揹抮寁應忣曬婰榐曇廤
                int cell = sindanKeisokuCd - 10;
                editBattInfoIdxEntry(battBO, BattInfoIdxEntryBO.NORMAL);
                editBattInfoEntry(cell, sindanKeisokuti, sindanKeisokuTani, BattInfoEntryBO.NGFLG_NORMAL);
            } else if (41 <= sindanKeisokuCd && sindanKeisokuCd <= 70) {
                // 崁斣c:拁揹抮寁應忣曬嶕堷丄拁揹抮寁應忣曬婰榐曇廤
                int cell = sindanKeisokuCd - 40;
                editBattInfoIdxEntry(battBO, BattInfoIdxEntryBO.NORMAL);
                editBattInfoEntry(cell, sindanKeisokuti, sindanKeisokuTani, BattInfoEntryBO.NGFLG_ABNORMAL);
            }
        } else {
            // CH斣崋偑愝掕偝傟偰偄側偄応崌
            OpeChgUtil.writeDebugLog(MHH, "CH斣崋枹愝掕");
        }
    }

    /**
     * <p>[奣 梫] 拁揹抮寁應忣曬嶕堷搊榐忣曬傪嶌惉偟傑偡丅 </p>
     * <p>[徻 嵶] 奩摉偡傞CH斣崋偺拁揹抮寁應忣曬嶕堷搊榐忣曬偑懚嵼偟側偄応崌偵嶌惉偟傑偡丅</p>
     * <p>[旛 峫] 嵟弶偺僐乕僪傪桳岠偲偡傞偨傔丄婛偵懚嵼偡傞応崌偼嶌惉偟傑偣傫丅</p>
     */
    private void createBattIdxEntBO() {
        String key = Integer.toString(chNo);
        if (battIdxEntMap.get(key) == null) {
            BattInfoIdxEntryBO battIdxEntBO = new BattInfoIdxEntryBO();
            battIdxEntBO.setChNo(chNo);
            battIdxEntBO.setSyuMdt(toTimestamp(syuMdt));
            battIdxEntMap.put(key, battIdxEntBO);
        }
    }

    /**
     * <p>[奣 梫] 拁揹抮寁應忣曬嶕堷傪曇廤偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * @param battBO 拁揹抮寁應忣曬庢摼張棟僷儔儊乕僞
     * @param syuKekka 庢摼寢壥
     */
    private void editBattInfoIdxEntry(BatteryInfoGetBO battBO, int syuKekka) {
        BattInfoIdxEntryBO battIdxEntBO = (BattInfoIdxEntryBO) battIdxEntMap.get(Integer.toString(chNo));
        battIdxEntBO.setEigyoCd(battBO.getEigyoCd());
        battIdxEntBO.setSotiId(battBO.getSotiId());
        battIdxEntBO.setZone(toZone(battBO.getShoriNo()));
        // STEP3-1巇條曄峏懳墳 曄峏峴(Mantis0000385)
        //battIdxEntBO.setSyuKekka(syuKekka);
        battIdxEntBO.setSyuKekka(battIdxEntBO.getSyuKekka() + syuKekka);
    }

    /**
     * <p>[奣 梫] 拁揹抮寁應忣曬嶕堷傪曇廤偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * <p>[棜 楌] 2008/01/29 STEP3-1(Mantis0000385) 巇條曄峏</p>
     * @param battBO 拁揹抮寁應忣曬庢摼張棟僷儔儊乕僞
     * @param keisokuti 憤揹埑
     */
    // STEP3-1巇條曄峏懳墳 曄峏峴(Mantis0000385)
    //private void editBattInfoIdxEntry(BatteryInfoGetBO battBO, int syuKekka, String keisokuti) {
    private void editBattInfoIdxEntry(BatteryInfoGetBO battBO, String keisokuti) {
        BattInfoIdxEntryBO battIdxEntBO = (BattInfoIdxEntryBO) battIdxEntMap.get(Integer.toString(chNo));
        // 張棟擔帪枹愝掕 傑偨偼 崱夞偺張棟擔帪偑嵟怴
        double souBattVlt = NullValueConstants.LONG_NULL;
        if (keisokuti.length() > 0) {
            // 屘忈娗棟ID:0000532 捛壛奐巒
            try {
            // 屘忈娗棟ID:0000532 捛壛廔椆
                souBattVlt = Double.parseDouble(keisokuti);
            // 屘忈娗棟ID:0000532 捛壛奐巒
            } catch (NumberFormatException e) {
                if (MHH.isDebug()) {
                    MHH.debug("寁應抣偺宍幃偑悢抣埲奜丗" + keisokuti);
                }
            }
            // 屘忈娗棟ID:0000532 捛壛廔椆
        }

        battIdxEntBO.setEigyoCd(battBO.getEigyoCd());
        battIdxEntBO.setSotiId(battBO.getSotiId());
        battIdxEntBO.setZone(toZone(battBO.getShoriNo()));
        // STEP3-1巇條曄峏懳墳 嶍彍峴(Mantis0000385)
        //battIdxEntBO.setSyuKekka(syuKekka);
        battIdxEntBO.setSouBattVlt(souBattVlt);
        battIdxEntBO.setSouBattVltTni(battBO.getSindanKeisokuTani());
    }

    /**
     * <p>[奣 梫] 拁揹抮寁應忣曬婰榐傪曇廤偟傑偡丅 </p>
     * <p>[徻 嵶] BMU捠怣堎忢帪偺曇廤傪峴偄傑偡丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     */
    private void editBattInfoEntryNull() {
        BattInfoIdxEntryBO battIdxEntBO = (BattInfoIdxEntryBO) battIdxEntMap.get(Integer.toString(chNo));
        BattInfoEntryBO battEntBO = battIdxEntBO.getBattInfoEntryBO(Integer.toString(NullValueConstants.INT_NULL));
        battEntBO.setCell(NullValueConstants.INT_NULL);
        battEntBO.setBattVlt(NullValueConstants.LONG_NULL);
        battEntBO.setBattVltTni(null);
        battEntBO.setNgFlg(BattInfoEntryBO.NGFLG_ABNORMAL);
        battIdxEntBO.putBattInfoEntryBO(Integer.toString(NullValueConstants.INT_NULL), battEntBO);
    }

    /**
     * <p>[奣 梫] 拁揹抮寁應忣曬婰榐傪曇廤偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 宍幃2偺張棟偱偡丅</p>
     * @param cell 僙儖斣崋
     * @param ngFlg 堎忢僼儔僌
     */
    private void editBattInfoEntry(int cell, int ngFlg) {
        String cellNo = Integer.toString(cell);
        BattInfoIdxEntryBO battIdxEntBO = (BattInfoIdxEntryBO) battIdxEntMap.get(Integer.toString(chNo));
        BattInfoEntryBO battEntBO = battIdxEntBO.getBattInfoEntryBO(cellNo);
        battEntBO.setCell(cell);
        battEntBO.setNgFlg(ngFlg);
        battIdxEntBO.putBattInfoEntryBO(cellNo, battEntBO);
    }

    /**
     * <p>[奣 梫] 拁揹抮寁應忣曬婰榐傪曇廤偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 宍幃3傑偨偼宍幃5偺張棟偱偡丅</p>
     * @param cell 僙儖斣崋
     * @param keisokuti 揹埑抣
     * @param battVltTni 揹埑抣丒扨埵
     * @param ngFlg 堎忢僼儔僌
     */
    private void editBattInfoEntry(int cell, String keisokuti, String battVltTni, int ngFlg) {

        double battVlt = NullValueConstants.LONG_NULL;
        if (keisokuti.length() > 0) {
            // 屘忈娗棟ID:0000532 捛壛奐巒
            try {
            // 屘忈娗棟ID:0000532 捛壛廔椆
                battVlt = Double.parseDouble(keisokuti);
            // 屘忈娗棟ID:0000532 捛壛奐巒
            } catch (NumberFormatException e) {
                if (MHH.isDebug()) {
                    MHH.debug("寁應抣偺宍幃偑悢抣埲奜丗" + keisokuti);
                }
            }
            // 屘忈娗棟ID:0000532 捛壛廔椆
        }
        String cellNo = Integer.toString(cell);
        BattInfoIdxEntryBO battIdxEntBO = (BattInfoIdxEntryBO) battIdxEntMap.get(Integer.toString(chNo));
        BattInfoEntryBO battEntBO = battIdxEntBO.getBattInfoEntryBO(cellNo);
        battEntBO.setCell(cell);
        battEntBO.setBattVlt(battVlt);
        battEntBO.setBattVltTni(battVltTni);
        battEntBO.setNgFlg(ngFlg);
        battIdxEntBO.putBattInfoEntryBO(cellNo, battEntBO);
    }

    /**
     * <p>[奣 梫] 擔晅(YYMMDDHH24MI)傪Timestamp宆偵偟偰曉偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * @param mdt 擔晅(YYMMDDHH24MI)
     * @return Timestamp宆偵曄姺偟偨擔晅
     */
    private Timestamp toTimestamp(String mdt) {
        int year = Integer.parseInt(new StringBuffer("20").append(mdt.substring(0, 2)).toString());
        int month = Integer.parseInt(mdt.substring(2, 4)) - 1;
        int date = Integer.parseInt(mdt.substring(4, 6));
        int hour = Integer.parseInt(mdt.substring(6, 8));
        int minute = Integer.parseInt(mdt.substring(8, 10));
        GregorianCalendar cal = (GregorianCalendar)new GregorianCalendar().clone();
        cal.set(year, month, date, hour, minute);
        cal.set(GregorianCalendar.SECOND, 0);
        cal.set(GregorianCalendar.MILLISECOND, 0);
        return new Timestamp(cal.getTimeInMillis());
    }

    /**
     * <p>[奣 梫] 張棟斣崋偐傜僝乕儞斣崋傪嶼弌偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * @param shoriNo 張棟斣崋
     * @return 僝乕儞斣崋
     */
    private int toZone(String shoriNo) {
        return Integer.parseInt(shoriNo, 16) - Integer.parseInt(OpeChgUtil.ZONE1, 16) + 1;
    }

    /**
     * <p>[奣 梫] 幚峴婡擻柤傪曉偟傑偡丅 </p>
     * <p>[徻 嵶] 摿偵偁傝傑偣傫丅</p>
     * <p>[旛 峫] 摿偵偁傝傑偣傫丅</p>
     * @return 幚峴婡擻柤
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: BatteryInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
