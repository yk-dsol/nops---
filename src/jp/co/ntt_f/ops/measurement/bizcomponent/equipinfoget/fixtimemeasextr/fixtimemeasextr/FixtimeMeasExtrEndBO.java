package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 定時計測採取終了依頼クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasExtrEndBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasExtrEndBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    static final String PARAM_KEY = "FIXTIMEMEASEXTRENDBO_PARAM_KEY";

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 定時計測スケジュールIDです。
     */
    private long teijiScheId;

    /**
     * スケジュール設定者IDです。
     */
    private String scheSetId;

    /**
     * スケジュール設定者名称です。
     */
    private String scheSetMdt;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public FixtimeMeasExtrEndBO() {
    }


    /**
     * <p>[概 要] 東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定時計測スケジュールID
     */
    public long getTeijiScheId() {
        return teijiScheId;
    }

    /**
     * <p>[概 要] 定時計測スケジュールIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTeijiScheId 定時計測スケジュールID
     */
    public void setTeijiScheId(long newTeijiScheId) {
        teijiScheId = newTeijiScheId;
    }

    /**
     * <p>[概 要] スケジュール設定者IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール設定者ID
     */
    public String getScheSetId() {
        return scheSetId;
    }

    /**
     * <p>[概 要] スケジュール設定者IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheSetId スケジュール設定者ID
     */
    public void setScheSetId(String newScheSetId) {
        scheSetId = newScheSetId;
    }

    /**
     * <p>[概 要] スケジュール設定者名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スケジュール設定者名称
     */
    public String getScheSetMdt() {
        return scheSetMdt;
    }

    /**
     * <p>[概 要] スケジュール設定者名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScheSetMdt スケジュール設定者名称
     */
    public void setScheSetMdt(String newScheSetMdt) {
        scheSetMdt = newScheSetMdt;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", userId = ");
        sb.append(userId);
        sb.append(", teijiScheId = ");
        sb.append(teijiScheId);
        sb.append(", scheSetId = ");
        sb.append(scheSetId);
        sb.append(", scheSetMdt = ");
        sb.append(scheSetMdt);

        return sb.toString();

    }

}

/*
 * $Log: FixtimeMeasExtrEndBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
