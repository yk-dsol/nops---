package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.dayreptinfoextr.monthrepttotal;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;

import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.MaxYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.MinYukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SumYukoFlgConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 日報情報記録取得格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/22 CWK2-0050 S後 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2007/02/22 野崎 啓史 CWK2-0050 S後 故障対応
 */
public class DayReptInfoRecCalcBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DayReptInfoRecCalcBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 日報情報記録（時間）です。
     */
    private ArrayList dayReptInfoHourRecList = new ArrayList();

    // CWK2-0050S後 追加開始
    /**
     * 日報情報記録（時間）です。
     */
    private ArrayList maxMinInfoList = new ArrayList();
    // CWK2-0050S後 追加開始

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 日報情報記録を１時間単位の情報に置き換えます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDayReptInfoRecList 日報情報記録リスト
     * @throws ParseException パース例外
     */
    public DayReptInfoRecCalcBO(ArrayList newDayReptInfoRecList) throws ParseException {

        int i = 0;
        DayReptInfoHourRecBO hourBO = null;
        DayReptInfoRecGetBO dayBO = null;

        while (i < newDayReptInfoRecList.size()) {

            dayBO = (DayReptInfoRecGetBO) newDayReptInfoRecList.get(i);

            // CWK2-0050S後 追加開始
            String keisokuMonth = MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO.getKeisokuDt());

            DayReptInfoMaxMinBO maxMinInfo = new DayReptInfoMaxMinBO();
            maxMinInfo.setKeisokuDt(dayBO.getKeisokuDt());
            maxMinInfo.setKeisokuMonth(keisokuMonth);
            maxMinInfo.setMinYukoFlg(dayBO.getMinYukoFlg());
            maxMinInfo.setMin(dayBO.getMin());
            maxMinInfo.setMinHm(dayBO.getMinHm());
            maxMinInfo.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            maxMinInfo.setMax(dayBO.getMax());
            maxMinInfo.setMaxHm(dayBO.getMaxHm());
            maxMinInfoList.add(maxMinInfo);
            // CWK2-0050S後 追加終了

            // ０時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR00));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku00());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd00());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg00());
            dayReptInfoHourRecList.add(hourBO);

            // １時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR01));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku01());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd01());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg01());
            dayReptInfoHourRecList.add(hourBO);

            //  ２時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR02));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku02());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErr2Cd02());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg02());
            dayReptInfoHourRecList.add(hourBO);

            //  ３時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR03));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku03());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd03());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg03());
            dayReptInfoHourRecList.add(hourBO);

            //  ４時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR04));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku04());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd04());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg04());
            dayReptInfoHourRecList.add(hourBO);

            //  ５時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR05));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku05());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd05());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg05());
            dayReptInfoHourRecList.add(hourBO);

            //  ６時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR06));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku06());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd06());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg06());
            dayReptInfoHourRecList.add(hourBO);

            //  ７時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR07));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku07());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd07());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg07());
            dayReptInfoHourRecList.add(hourBO);

            //  ８時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR08));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku08());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd08());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg08());
            dayReptInfoHourRecList.add(hourBO);

            //  ９時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR09));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku09());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd09());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg09());
            dayReptInfoHourRecList.add(hourBO);

            //  １０時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR10));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku10());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd10());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg10());
            dayReptInfoHourRecList.add(hourBO);

            //  １１時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR11));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku11());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd11());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg11());
            dayReptInfoHourRecList.add(hourBO);

            //  １２時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR12));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku12());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd12());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg12());
            dayReptInfoHourRecList.add(hourBO);

            //  １３時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR13));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku13());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd13());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg13());
            dayReptInfoHourRecList.add(hourBO);

            //  １４時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR14));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku14());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd14());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg14());
            dayReptInfoHourRecList.add(hourBO);

            //  １５時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR15));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku15());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd15());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg15());
            dayReptInfoHourRecList.add(hourBO);

            //  １６時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR16));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku16());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd16());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg16());
            dayReptInfoHourRecList.add(hourBO);

            //  １７時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR17));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku17());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd17());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg17());
            dayReptInfoHourRecList.add(hourBO);

            //  １８時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR18));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku18());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd18());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg18());
            dayReptInfoHourRecList.add(hourBO);

            //  １９時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR19));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku19());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd19());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg19());
            dayReptInfoHourRecList.add(hourBO);

            //  ２０時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR20));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku20());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd20());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg20());
            dayReptInfoHourRecList.add(hourBO);

            //  ２１時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR21));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku21());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd21());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg21());
            dayReptInfoHourRecList.add(hourBO);

            //  ２２時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR22));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku22());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd22());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg22());
            dayReptInfoHourRecList.add(hourBO);

            //  ２３時の計測値格納
            hourBO = new DayReptInfoHourRecBO();
            hourBO.setNippoSakuinId(dayBO.getNippoSakuinId());
            hourBO.setKeisokuDt(dayBO.getKeisokuDt());
            hourBO
                            .setKeisokuMonth(MonthReptTotalUtil.convertKeisokuDtToMonth(dayBO
                                            .getKeisokuDt()));
            hourBO.setKeisokuDateTime(MonthReptTotalUtil.convertKeisokuDateTime(dayBO
                            .getKeisokuDt(), DayReptInfoHourRecBO.HOUR23));
            // CWK2-0050S後 削除開始
            //hourBO.setMinYukoFlg(dayBO.getMinYukoFlg());
            //hourBO.setMin(dayBO.getMin());
            //hourBO.setMinHm(dayBO.getMinHm());
            //hourBO.setMaxYukoFlg(dayBO.getMaxYukoFlg());
            //hourBO.setMax(dayBO.getMax());
            //hourBO.setMaxHm(dayBO.getMaxHm());
            // CWK2-0050S後 削除終了
            hourBO.setKeisoku(dayBO.getKeisoku23());
            hourBO.setKeisokuErrCd(dayBO.getKeisokuErrCd23());
            hourBO.setSinsetuFlg(dayBO.getSinsetuFlg23());
            dayReptInfoHourRecList.add(hourBO);

            // カウンタアップ
            i++;
        }
    }

    /**
     * <p>[概 要] 日報情報記録（時間）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日報情報記録（時間）
     */
    public ArrayList getDayReptInfoHourRecList() {
        return dayReptInfoHourRecList;
    }

    /**
     * <p>[概 要] 日報情報記録（時間）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDayReptInfoHourRecList 日報情報記録（時間）
     */
    public void setDayReptInfoHourRecList(ArrayList newDayReptInfoHourRecList) {
        dayReptInfoHourRecList = newDayReptInfoHourRecList;
    }

    /**
     * <p>[概 要] 日報･月報記録索引IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 日報･月報記録索引ID
     */
    public long getNippoSakuinId() {
        DayReptInfoHourRecBO hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(0);
        return hourBO.getNippoSakuinId();
    }

    /**
     * <p>[概 要] 計測年月リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測年月リスト
     */
    public ArrayList getKensokuYmList() {
        ArrayList kensokuYmList = new ArrayList();
        int i = 0;
        DayReptInfoHourRecBO hourBO = null;
        String kensokuYm = new String();
        boolean hikakuflg = false;
        // 日報情報記録（時間単位）のレコード件数分ループ
        while (i < dayReptInfoHourRecList.size()) {
            hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
            if (hikakuflg) {
                if (!kensokuYm.equals(hourBO.getKeisokuMonth())) {
                    kensokuYm = hourBO.getKeisokuMonth();
                    kensokuYmList.add(kensokuYm);
                }
            } else {
                kensokuYm = hourBO.getKeisokuMonth();
                kensokuYmList.add(kensokuYm);
                hikakuflg = true;
            }
            i++;
        }
        return kensokuYmList;
    }

    /**
     * <p>[概 要] 月報集計日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKensokuYm 計測年月
     * @param newGeppoSumMdt 月報集計日時
     * @return 月報集計日時
     * @throws ParseException パース例外
     */
    public Timestamp getGeppoSumMdt(String newKensokuYm, Timestamp newGeppoSumMdt)
                    throws ParseException {
        Timestamp geppoSumMdt = MonthReptTotalUtil.getInitKeisokuDt();
        int i = 0;
        DayReptInfoHourRecBO hourBO = null;
        // 日報情報記録（時間単位）のレコード件数分ループ
        while (i < dayReptInfoHourRecList.size()) {
            hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
            if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
                // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
                if (hourBO.getKeisokuErrCd() != KeisokuErrCdConstants.INITIAL_VALUE) {
                    // 計測値エラーコードが未設定以外であること
                    geppoSumMdt = hourBO.getKeisokuDateTime();
                }
            }
            i++;
        }
        return geppoSumMdt;
    }

    /**
     * <p>[概 要] 集計有効無効フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKensokuYm 計測年月
     * @param newGeppoSumMdt 月報集計日時
     * @return 集計有効無効フラグ
     */
    public int getSumYukoFlg(String newKensokuYm, Timestamp newGeppoSumMdt) {
        int sumYukoFlg = SumYukoFlgConstants.FLAG_OFF;
        int i = 0;
        DayReptInfoHourRecBO hourBO = null;
        // 日報情報記録（時間単位）のレコード件数分ループ
        while (i < dayReptInfoHourRecList.size()) {
            hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
            if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
                // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
                if (hourBO.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
                    // 計測値エラーコードが１件でも正常の場合、有効を設定
                    sumYukoFlg = SumYukoFlgConstants.FLAG_ON;
                }
            }
            i++;
        }
        return sumYukoFlg;
    }

    /**
     * <p>[概 要] 最大値・最小値情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/02/23 CWK2-0050 SI 対応により追加。</p>
     * @param newKensokuYm 計測年月
     * @return 最大値・最小値情報
     * @throws ParseException パース例外
     */
    DayReptInfoMaxMinBO getMaxMinInfo(String newKensokuYm) throws ParseException {
        DayReptInfoMaxMinBO resInfo = new DayReptInfoMaxMinBO();

        for (int i = 0; i < maxMinInfoList.size(); i++) {
            DayReptInfoMaxMinBO dayInfo = (DayReptInfoMaxMinBO)maxMinInfoList.get(i);

            if (!dayInfo.getKeisokuMonth().equals(newKensokuYm)) {
                // 当月分以外は処理しない
                continue;
            }

            // 最小値
            if (dayInfo.getMinYukoFlg() == MinYukoFlgConstants.NORMAL
                    && (((resInfo.getMinYukoFlg() == MinYukoFlgConstants.NORMAL)
                            && resInfo.getMin().compareTo(dayInfo.getMin()) > 0)
                            || resInfo.getMinYukoFlg() != MinYukoFlgConstants.NORMAL)) {

                resInfo.setMinYukoFlg(MinYukoFlgConstants.NORMAL);
                resInfo.setMin(dayInfo.getMin());
                resInfo.setMinMmMdt(
                        MonthReptTotalUtil.convertKeisokuDateTime(dayInfo.getKeisokuDt(), dayInfo.getMinHm()));
            } else if (dayInfo.getMinYukoFlg() == MinYukoFlgConstants.SETUP
                    && (resInfo.getMin() == null || resInfo.getMin().compareTo(dayInfo.getMin()) > 0)
                    && resInfo.getMinYukoFlg() != MinYukoFlgConstants.NORMAL) {

                resInfo.setMinYukoFlg(MinYukoFlgConstants.SETUP);
                resInfo.setMin(dayInfo.getMin());
                resInfo.setMinMmMdt(
                        MonthReptTotalUtil.convertKeisokuDateTime(dayInfo.getKeisokuDt(), dayInfo.getMinHm()));
            }

            // 最大値
            if (dayInfo.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL
                    && (((resInfo.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL)
                            && resInfo.getMax().compareTo(dayInfo.getMax()) < 0)
                            || resInfo.getMaxYukoFlg() != MaxYukoFlgConstants.NORMAL)) {

                resInfo.setMaxYukoFlg(MaxYukoFlgConstants.NORMAL);
                resInfo.setMax(dayInfo.getMax());
                resInfo.setMaxMmMdt(
                        MonthReptTotalUtil.convertKeisokuDateTime(dayInfo.getKeisokuDt(), dayInfo.getMaxHm()));
            } else if (dayInfo.getMaxYukoFlg() == MaxYukoFlgConstants.SETUP
                    && (resInfo.getMax() == null || resInfo.getMax().compareTo(dayInfo.getMax()) < 0)
                    && resInfo.getMaxYukoFlg() != MaxYukoFlgConstants.NORMAL) {

                resInfo.setMaxYukoFlg(MaxYukoFlgConstants.SETUP);
                resInfo.setMax(dayInfo.getMax());
                resInfo.setMaxMmMdt(
                        MonthReptTotalUtil.convertKeisokuDateTime(dayInfo.getKeisokuDt(), dayInfo.getMaxHm()));
            }
        }
        return resInfo;
    }

    // CWK2-0050S後 削除開始
    ///**
    // * <p>[概 要] 最小値状態CDを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 最小値状態CD
    // */
    //public int getMinYukoFlg(String newKensokuYm, Timestamp newGeppoSumMdt) {
    //    int minYukoFlg = MinYukoFlgConstants.FLAG_OFF;
    //    int i = 0;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
    //            // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
    //            if (hourBO.getMinYukoFlg() == MinYukoFlgConstants.NORMAL) {
    //                // 最小値状態CDが通常の場合、有効を設定
    //                minYukoFlg = MinYukoFlgConstants.NORMAL;
    //            }
    //        }
    //        i++;
    //    }
    //    return minYukoFlg;
    //}

    ///**
    // * <p>[概 要] 最小値/計測月を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 最小値/計測月
    // */
    //public BigDecimal getMinKeisokuMm(String newKensokuYm, Timestamp newGeppoSumMdt) {
    //    BigDecimal minKeisokuMm = new BigDecimal(0.0);
    //    boolean hikakuflg = false;
    //    int i = 0;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
    //            // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
    //            if (hourBO.getMinYukoFlg() != MinYukoFlgConstants.IMPOSSIBLE) {
    //                // 最小値状態CDが使用不可でないこと
    //                if (hourBO.getMinYukoFlg() != MinYukoFlgConstants.FLAG_OFF) {
    //                    // 最小値状態CDが無効でないこと
    //                    if (hikakuflg) {
    //                        if (minKeisokuMm.compareTo(hourBO.getMin()) > 0) {
    //                            minKeisokuMm = hourBO.getMin();
    //                        }
    //                    } else {
    //                        minKeisokuMm = hourBO.getMin();
    //                        hikakuflg = true;
    //                    }
    //                }
    //            }
    //        }
    //        i++;
    //    }
    //    return minKeisokuMm;
    //}

    ///**
    // * <p>[概 要] 最小値日時分/計測月を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 最小値日時分/計測月
    // * @throws ParseException パース例外
    // */
    //public Timestamp getMinMmMdt(String newKensokuYm, Timestamp newGeppoSumMdt)
    //                throws ParseException {
    //    Timestamp minMmMdt = null;
    //    BigDecimal minKeisokuMm = new BigDecimal(0.0);
    //    int i = 0;
    //    boolean hikakuflg = false;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
    //            // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
    //            if (hourBO.getMinYukoFlg() != MinYukoFlgConstants.IMPOSSIBLE) {
    //                // 最小値状態CDが使用不可でないこと
    //                if (hourBO.getMinYukoFlg() != MinYukoFlgConstants.FLAG_OFF) {
    //                    // 最小値状態CDが無効でないこと
    //                    if (hikakuflg) {
    //                        if (minKeisokuMm.compareTo(hourBO.getMin()) > 0) {
    //                            minKeisokuMm = hourBO.getMin();
    //                            minMmMdt = MonthReptTotalUtil.convertKeisokuDateTime(hourBO
    //                                            .getKeisokuDt(), hourBO.getMinHm());
    //                        }
    //                    } else {
    //                        minKeisokuMm = hourBO.getMin();
    //                        minMmMdt = MonthReptTotalUtil.convertKeisokuDateTime(hourBO
    //                                        .getKeisokuDt(), hourBO.getMinHm());
    //                        hikakuflg = true;
    //                    }
    //                }
    //            }
    //        }
    //        i++;
    //    }
    //    return minMmMdt;
    //}

    ///**
    // * <p>[概 要] 最小負荷率有効無効フラグを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 最小負荷率有効無効フラグ
    // */
    //public int getMinHukaFlg(String newKensokuYm, Timestamp newGeppoSumMdt) {
    //    int minHukaFlg = MinHukaFlgConstants.FLAG_OFF;
    //    int i = 0;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuDateTime().after(newGeppoSumMdt)) {
    //            // 月報集計日時よりも以降の計測日時であること
    //            if (hourBO.getMinYukoFlg() == MinYukoFlgConstants.NORMAL) {
    //                // 最小値状態CDが通常の場合、有効を設定
    //                minHukaFlg = MinHukaFlgConstants.FLAG_ON;
    //            }
    //        }
    //        i++;
    //    }
    //    return minHukaFlg;
    //}

    ///**
    // * <p>[概 要] 最小値状態CDの使用不可有無を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 日報情報記録レコードの最小値状態CDが全て使用不可の場合trueを返します。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 使用不可有無フラグ
    // */
    //public boolean getMinYukoImpossibleFlg(String newKensokuYm, Timestamp newGeppoSumMdt) {
    //    boolean impossibleFlg = true;
    //    int i = 0;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
    //            // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
    //            if (hourBO.getMinYukoFlg() != MinYukoFlgConstants.IMPOSSIBLE) {
    //                // 最小値状態CDに使用不可以外が存在する場合
    //                if (hourBO.getMinYukoFlg() != MinYukoFlgConstants.FLAG_OFF) {
    //                    // 最小値状態CDに無効以外が存在する場合
    //                    impossibleFlg = false;
    //                }
    //            }
    //        }
    //        i++;
    //    }
    //    return impossibleFlg;
    //}

    ///**
    // * <p>[概 要] 最大値状態CDを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 最大値状態CD
    // */
    //public int getMaxYukoFlg(String newKensokuYm, Timestamp newGeppoSumMdt) {
    //    int maxYukoFlg = MaxYukoFlgConstants.FLAG_OFF;
    //    int i = 0;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
    //            // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
    //            if (hourBO.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL) {
    //                // 最大値状態CDが通常の場合、有効を設定
    //                maxYukoFlg = MaxYukoFlgConstants.NORMAL;
    //            }
    //        }
    //        i++;
    //    }
    //    return maxYukoFlg;
    //}

    ///**
    // * <p>[概 要] 最大値/計測月を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 最大値/計測月
    // */
    //public BigDecimal getMaxKeisokuMm(String newKensokuYm, Timestamp newGeppoSumMdt) {
    //    BigDecimal maxKeisokuMm = new BigDecimal(0.0);
    //    int i = 0;
    //    boolean hikakuflg = false;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
    //            // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
    //            if (hourBO.getMaxYukoFlg() != MaxYukoFlgConstants.IMPOSSIBLE) {
    //                // 最大値状態CDが使用不可でないこと
    //                if (hourBO.getMaxYukoFlg() != MaxYukoFlgConstants.FLAG_OFF) {
    //                    // 最大値状態CDが無効でないこと
    //                    if (hikakuflg) {
    //                        if (maxKeisokuMm.compareTo(hourBO.getMax()) < 0) {
    //                            maxKeisokuMm = hourBO.getMax();
    //                        }
    //                    } else {
    //                        maxKeisokuMm = hourBO.getMax();
    //                        hikakuflg = true;
    //                    }
    //                }
    //            }
    //        }
    //        i++;
    //    }
    //    return maxKeisokuMm;
    //}

    ///**
    // * <p>[概 要] 最大値日時分/計測月を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 最大値日時分/計測月
    // * @throws ParseException パース例外
    // */
    //public Timestamp getMaxMmMdt(String newKensokuYm, Timestamp newGeppoSumMdt)
    //                throws ParseException {
    //    Timestamp maxMmMdt = null;
    //    BigDecimal maxKeisokuMm = new BigDecimal(0.0);
    //    boolean hikakuflg = false;
    //    int i = 0;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
    //            // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
    //            if (hourBO.getMaxYukoFlg() != MaxYukoFlgConstants.IMPOSSIBLE) {
    //                // 最大値状態CDが使用不可でないこと
    //                if (hourBO.getMaxYukoFlg() != MaxYukoFlgConstants.FLAG_OFF) {
    //                    // 最大値状態CDが無効でないこと
    //                    if (hikakuflg) {
    //                        if (maxKeisokuMm.compareTo(hourBO.getMax()) < 0) {
    //                            maxKeisokuMm = hourBO.getMax();
    //                            maxMmMdt = MonthReptTotalUtil.convertKeisokuDateTime(hourBO
    //                                            .getKeisokuDt(), hourBO.getMaxHm());
    //                        }
    //                    } else {
    //                        maxKeisokuMm = hourBO.getMax();
    //                        maxMmMdt = MonthReptTotalUtil.convertKeisokuDateTime(hourBO
    //                                        .getKeisokuDt(), hourBO.getMaxHm());
    //                        hikakuflg = true;
    //                    }
    //                }
    //            }
    //        }
    //        i++;
    //    }
    //    return maxMmMdt;
    //}

    ///**
    // * <p>[概 要] 最大負荷率有効無効フラグを返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 最大負荷率有効無効フラグ
    // */
    //public int getMaxHukaFlg(String newKensokuYm, Timestamp newGeppoSumMdt) {
    //    int maxHukaFlg = MaxHukaFlgConstants.FLAG_OFF;
    //    int i = 0;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
    //            // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
    //            if (hourBO.getMaxYukoFlg() == MaxYukoFlgConstants.NORMAL) {
    //                // 最大値状態CDが通常の場合、有効を設定
    //                maxHukaFlg = MaxHukaFlgConstants.FLAG_ON;
    //            }
    //        }
    //        i++;
    //    }
    //    return maxHukaFlg;
    //}

    ///**
    // * <p>[概 要] 最大値状態CDの使用不可有無を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 日報情報記録レコードの最大値状態CDが全て使用不可の場合trueを返します。</p>
    // * @param newKensokuYm 計測年月
    // * @param newGeppoSumMdt 月報集計日時
    // * @return 使用不可有無フラグ
    // */
    //public boolean getMaxYukoImpossibleFlg(String newKensokuYm, Timestamp newGeppoSumMdt) {
    //    boolean impossibleFlg = true;
    //    int i = 0;
    //    DayReptInfoHourRecBO hourBO = null;
    //    // 日報情報記録（時間単位）のレコード件数分ループ
    //    while (i < dayReptInfoHourRecList.size()) {
    //        hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
    //        if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
    //            // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
    //            if (hourBO.getMaxYukoFlg() != MaxYukoFlgConstants.IMPOSSIBLE) {
    //                // 最大値状態CDに使用不可以外が存在する場合
    //                if (hourBO.getMaxYukoFlg() != MaxYukoFlgConstants.FLAG_OFF) {
    //                    // 最大値状態CDに無効以外が存在する場合
    //                    impossibleFlg = false;
    //                }
    //            }
    //        }
    //        i++;
    //    }
    //    return impossibleFlg;
    //}
    // CWK2-0050S後 削除終了

    /**
     * <p>[概 要] 計測合計値(通常)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKensokuYm 計測年月
     * @param newGeppoSumMdt 月報集計日時
     * @return 計測合計値(通常)
     */
    public BigDecimal getKeisokuSumTu(String newKensokuYm, Timestamp newGeppoSumMdt) {
        BigDecimal keisokuSumTu = new BigDecimal(0.0);
        int i = 0;
        DayReptInfoHourRecBO hourBO = null;
        // 日報情報記録（時間単位）のレコード件数分ループ
        while (i < dayReptInfoHourRecList.size()) {
            hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
            if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
                // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
                if (hourBO.getKeisokuDateTime().after(newGeppoSumMdt)) {
                    // 月報集計日時よりも以降の計測日時であること
                    if (hourBO.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
                        // 計測値エラーコードが正常であること
                        if (hourBO.getSinsetuFlg() == SinsetuFlgConstants.FLAG_OFF) {
                            // 新設中試験モードフラグが新設中以外であること
                            keisokuSumTu = keisokuSumTu.add(hourBO.getKeisoku());
                        }
                    }
                }
            }
            i++;
        }
        return keisokuSumTu;
    }

    /**
     * <p>[概 要] 計測値取得回数合計(通常)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKensokuYm 計測年月
     * @param newGeppoSumMdt 月報集計日時
     * @return 計測値取得回数合計(通常)
     */
    public int getKeisokuKeiTu(String newKensokuYm, Timestamp newGeppoSumMdt) {
        int keisokuKeiTu = 0;
        int i = 0;
        DayReptInfoHourRecBO hourBO = null;
        // 日報情報記録（時間単位）のレコード件数分ループ
        while (i < dayReptInfoHourRecList.size()) {
            hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
            if (hourBO.getKeisokuMonth().equals(newKensokuYm)) {
                // 日報情報記録（時間単位）の計測日と計測年月が同一の年月であること
                if (hourBO.getKeisokuDateTime().after(newGeppoSumMdt)) {
                    // 月報集計日時よりも以降の計測日時であること
                    if (hourBO.getKeisokuErrCd() == KeisokuErrCdConstants.NORMAL) {
                        // 計測値エラーコードが正常であること
                        if (hourBO.getSinsetuFlg() == SinsetuFlgConstants.FLAG_OFF) {
                            // 新設中試験モードフラグが新設中以外であること
                            keisokuKeiTu++;
                        }
                    }
                }
            }
            i++;
        }
        return keisokuKeiTu;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        int i = 0;
        DayReptInfoHourRecBO hourBO = null;
        // 日報情報記録（時間単位）のレコード件数分ループ
        while (i < dayReptInfoHourRecList.size()) {
            hourBO = (DayReptInfoHourRecBO) dayReptInfoHourRecList.get(i);
            sb.append("DayReptInfoHourRecBO [");
            sb.append(i);
            sb.append("] = ");
            sb.append(hourBO.toString());
            i++;
        }
        return sb.toString();
    }
}

/*
 * $Log: DayReptInfoRecCalcBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
