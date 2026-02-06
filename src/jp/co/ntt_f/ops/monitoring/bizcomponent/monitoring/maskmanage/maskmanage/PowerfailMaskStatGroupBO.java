package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 停電マスク状態グループを表現します。</p>
 * <p>[詳 細] マスク管理機能内において使用します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/04/03 CW22-0210SI 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大羽 秀樹
 * @author 2007/04/03 松島 寿 CW22-0210SI 対応
 */
final class PowerfailMaskStatGroupBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskStatGroupBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルＩＤです。
     */
    private String bilId = null;

    /**
     * 停電マスク状態フラグです。
     */
    private int tidenMskPosFlg = NullValueConstants.INT_NULL;

    /**
     * 停電待ち判定フラグです。
     */
    private int tidenmachiFlg = NullValueConstants.INT_NULL;

    // CW22-0210SI 追加開始
    /**
     * 停電待ち判定フラグ2です。
     */
    private int tidenmachiFlg2 = NullValueConstants.INT_NULL;
    // CW22-0210SI 追加終了

    /**
     * エンジン有無フラグです。
     */
    private int engineFlg = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PowerfailMaskStatGroupBO() {
    }


    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBilId() {
        return bilId;
    }

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBilId ビルＩＤ
     */
    public void setBilId(String newBilId) {
        bilId = newBilId;
    }

    /**
     * <p>[概 要] 停電マスク状態フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電マスク状態フラグ
     */
    public int getTidenMskPosFlg() {
        return tidenMskPosFlg;
    }

    /**
     * <p>[概 要] 停電マスク状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenMskPosFlg 停電マスク状態フラグ
     */
    public void setTidenMskPosFlg(int newTidenMskPosFlg) {
        tidenMskPosFlg = newTidenMskPosFlg;
    }

    /**
     * <p>[概 要] 停電待ち判定フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電待ち判定フラグ
     */
    public int getTidenmachiFlg() {
        return tidenmachiFlg;
    }

    /**
     * <p>[概 要] 停電待ち判定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmachiFlg 停電待ち判定フラグ
     */
    public void setTidenmachiFlg(int newTidenmachiFlg) {
        tidenmachiFlg = newTidenmachiFlg;
    }

    // CW22-0210SI 追加開始
    /**
     * <p>[概 要] 停電待ち判定フラグ2を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電待ち判定フラグ2
     */
    public int getTidenmachiFlg2() {
        return tidenmachiFlg2;
    }

    /**
     * <p>[概 要] 停電待ち判定フラグ2を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTidenmachiFlg2 停電待ち判定フラグ2
     */
    public void setTidenmachiFlg2(int newTidenmachiFlg2) {
        tidenmachiFlg2 = newTidenmachiFlg2;
    }
    // CW22-0210SI 追加終了

    /**
     * <p>[概 要] エンジン有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン有無フラグ
     */
    public int getEngineFlg() {
        return engineFlg;
    }

    /**
     * <p>[概 要] エンジン有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEngineFlg エンジン有無フラグ
     */
    public void setEngineFlg(int newEngineFlg) {
        engineFlg = newEngineFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("PowerfailMaskStatGroupBO = {");
        sb.append("bilId = ");
        sb.append(bilId);
        sb.append(", tidenMskPosFlg = ");
        sb.append(tidenMskPosFlg);
        sb.append(", tidenmachiFlg = ");
        sb.append(tidenmachiFlg);
        // CW22-0210SI 追加開始
        sb.append(", tidenmachiFlg2 = ");
        sb.append(tidenmachiFlg2);
        // CW22-0210SI 追加終了
        sb.append(", engineFlg = ");
        sb.append(engineFlg);
        sb.append("}");

        return new String(sb);
    }

}

/*
 * $Log: PowerfailMaskStatGroupBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
