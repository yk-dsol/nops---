package jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest;

import java.sql.Timestamp;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] システム警報試験実施依頼応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/07 CWK2-0084 SI4 対応。</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/07 藤本 薫 CWK2-0084 SI4 項目追加
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 */
public final class SystemAlarmTestActReplyMsgBO extends AbstractSystemAlarmTestResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestActReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 試験結果Ｍ系ＣＤです。
     */
    private int sikenkmCd = NullValueConstants.INT_NULL;

    /**
     * 試験結果Ｂ系ＣＤです。
     */
    private int sikenkbCd = NullValueConstants.INT_NULL;

    /**
     * 試験状態ＣＤです。
     */
    private String sknjisCd = null;

    /**
     * 試験要求開始日時です。
     */
    private Timestamp sikenYokyuDt = null;

    /**
     * 新Ｂ系接続有無です。
     */
    private int nblineFlg = NullValueConstants.INT_NULL;

    /**
     * 旧Ｂ系接続有無です。
     */
    private int oblineFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報有無 Ｍ系（ＳＭＪ）です。
     */
    private int keihoSmjmFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報有無 Ｍ系（ＭＪ）です。
     */
    private int keihoMjmFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報有無 Ｍ系（停電）です。
     */
    private int keihoTeimFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報有無 Ｍ系（ＭＮ）です。
     */
    private int keihoMnmFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報有無 Ｂ系（ＭＪ）です。
     */
    private int keihoMjbFlg = NullValueConstants.INT_NULL;

    /**
     * 発生中警報有無 Ｂ系（ＭＮ）です。
     */
    private int keihoMnbFlg = NullValueConstants.INT_NULL;

    // CWK2-0084 SI4 追加開始
    /**
     * システム警報試験管理IDです。
     */
    private long sytskId = NullValueConstants.LONG_NULL;
    // CWK2-0084 SI4 追加終了

    // v3_1-56 追加開始
    /**
     * Ｍ系警報履歴情報です。
     */
    private KeihorInfoBO keihorInfoMKei = null;

    /**
     * Ｂ系警報履歴情報です。
     */
    private KeihorInfoBO keihorInfoBKei = null;
    // v3_1-56 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    SystemAlarmTestActReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);

    }


    /**
     * <p>[概 要] 試験結果Ｍ系ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果Ｍ系ＣＤ
     */
    public int getSikenkmCd() {
        return sikenkmCd;
    }

    /**
     * <p>[概 要] 試験結果Ｍ系ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkmCd 試験結果Ｍ系ＣＤ
     */
    public void setSikenkmCd(int newSikenkmCd) {
        sikenkmCd = newSikenkmCd;
    }

    /**
     * <p>[概 要] 試験結果Ｂ系ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験結果Ｂ系ＣＤ
     */
    public int getSikenkbCd() {
        return sikenkbCd;
    }

    /**
     * <p>[概 要] 試験結果Ｂ系ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenkbCd 試験結果Ｂ系ＣＤ
     */
    public void setSikenkbCd(int newSikenkbCd) {
        sikenkbCd = newSikenkbCd;
    }

    /**
     * <p>[概 要] 試験状態ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験状態ＣＤ
     */
    public String getSknjisCd() {
        return sknjisCd;
    }

    /**
     * <p>[概 要] 試験状態ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknjisCd 試験状態ＣＤ
     */
    public void setSknjisCd(String newSknjisCd) {
        sknjisCd = newSknjisCd;
    }

    /**
     * <p>[概 要] 試験要求開始日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験要求開始日時
     */
    public Timestamp getSikenYokyuDt() {
        return sikenYokyuDt;
    }

    /**
     * <p>[概 要] 試験要求開始日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSikenYokyuDt 試験要求開始日時
     */
    public void setSikenYokyuDt(Timestamp newSikenYokyuDt) {
        sikenYokyuDt = newSikenYokyuDt;
    }

    /**
     * <p>[概 要] 新Ｂ系接続有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 新Ｂ系接続有無
     */
    public int getNblineFlg() {
        return nblineFlg;
    }

    /**
     * <p>[概 要] 新Ｂ系接続有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newNblineFlg 新Ｂ系接続有無
     */
    public void setNblineFlg(int newNblineFlg) {
        nblineFlg = newNblineFlg;
    }

    /**
     * <p>[概 要] 旧Ｂ系接続有無を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 旧Ｂ系接続有無
     */
    public int getOblineFlg() {
        return oblineFlg;
    }

    /**
     * <p>[概 要] 旧Ｂ系接続有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOblineFlg 旧Ｂ系接続有無
     */
    public void setOblineFlg(int newOblineFlg) {
        oblineFlg = newOblineFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｍ系（ＳＭＪ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報有無 Ｍ系（ＳＭＪ）
     */
    public int getKeihoSmjmFlg() {
        return keihoSmjmFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｍ系（ＳＭＪ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSmjmFlg 発生中警報有無 Ｍ系（ＳＭＪ）
     */
    public void setKeihoSmjmFlg(int newKeihoSmjmFlg) {
        keihoSmjmFlg = newKeihoSmjmFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｍ系（ＭＪ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報有無 Ｍ系（ＭＪ）
     */
    public int getKeihoMjmFlg() {
        return keihoMjmFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｍ系（ＭＪ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMjmFlg 発生中警報有無 Ｍ系（ＭＪ）
     */
    public void setKeihoMjmFlg(int newKeihoMjmFlg) {
        keihoMjmFlg = newKeihoMjmFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｍ系（停電）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報有無 Ｍ系（停電）
     */
    public int getKeihoTeimFlg() {
        return keihoTeimFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｍ系（停電）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoTeimFlg 発生中警報有無 Ｍ系（停電）
     */
    public void setKeihoTeimFlg(int newKeihoTeimFlg) {
        keihoTeimFlg = newKeihoTeimFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｍ系（ＭＮ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報有無 Ｍ系（ＭＮ）
     */
    public int getKeihoMnmFlg() {
        return keihoMnmFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｍ系（ＭＮ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMnmFlg 発生中警報有無 Ｍ系（ＭＮ）
     */
    public void setKeihoMnmFlg(int newKeihoMnmFlg) {
        keihoMnmFlg = newKeihoMnmFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｂ系（ＭＪ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報有無 Ｂ系（ＭＪ）
     */
    public int getKeihoMjbFlg() {
        return keihoMjbFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｂ系（ＭＪ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMjbFlg 発生中警報有無 Ｂ系（ＭＪ）
     */
    public void setKeihoMjbFlg(int newKeihoMjbFlg) {
        keihoMjbFlg = newKeihoMjbFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｂ系（ＭＮ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報有無 Ｂ系（ＭＮ）
     */
    public int getKeihoMnbFlg() {
        return keihoMnbFlg;
    }

    /**
     * <p>[概 要] 発生中警報有無 Ｂ系（ＭＮ）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoMnbFlg 発生中警報有無 Ｂ系（ＭＮ）
     */
    public void setKeihoMnbFlg(int newKeihoMnbFlg) {
        keihoMnbFlg = newKeihoMnbFlg;
    }

    /**
     * <p>[概 要] システム警報試験管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084 SI4対応により追加。</p>
     * @return システム警報試験管理ID
     */
    public long getSytskId() {
        return sytskId;
    }

    /**
     * <p>[概 要] システム警報試験管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0084 SI4対応により追加。</p>
     * @param newSytskId システム警報試験管理ID
     */
    public void setSytskId(long newSytskId) {
        sytskId = newSytskId;
    }

    /**
     * <p>[概 要] Ｍ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return Ｍ系警報履歴情報
     */
    public KeihorInfoBO getKeihorInfoMKei() {
        return keihorInfoMKei;
    }

    /**
     * <p>[概 要] Ｍ系警報履歴情報 を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newKeihorInfoMKei Ｍ系警報履歴情報
     */
    public void setKeihorInfoMKei(KeihorInfoBO newKeihorInfoMKei) {
        keihorInfoMKei = newKeihorInfoMKei;
    }

    /**
     * <p>[概 要] Ｂ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @return Ｂ系警報履歴情報
     */
    public KeihorInfoBO getKeihorInfoBKei() {
        return keihorInfoBKei;
    }

    /**
     * <p>[概 要] Ｂ系警報履歴情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param newKeihorInfoBKei Ｂ系警報履歴情報
     */
    public void setKeihorInfoBKei(KeihorInfoBO newKeihorInfoBKei) {
        keihorInfoBKei = newKeihorInfoBKei;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", sikenkmCd = ");
        sb.append(sikenkmCd);
        sb.append(", sikenkbCd = ");
        sb.append(sikenkbCd);
        sb.append(", sknjisCd = ");
        sb.append(sknjisCd);
        sb.append(", sikenYokyuDt = ");
        sb.append(sikenYokyuDt);
        sb.append(", nblineFlg = ");
        sb.append(nblineFlg);
        sb.append(", oblineFlg = ");
        sb.append(oblineFlg);
        sb.append(", keihoSmjmFlg = ");
        sb.append(keihoSmjmFlg);
        sb.append(", keihoMjmFlg = ");
        sb.append(keihoMjmFlg);
        sb.append(", keihoTeimFlg = ");
        sb.append(keihoTeimFlg);
        sb.append(", keihoMnmFlg = ");
        sb.append(keihoMnmFlg);
        sb.append(", keihoMjbFlg = ");
        sb.append(keihoMjbFlg);
        sb.append(", keihoMnbFlg = ");
        sb.append(keihoMnbFlg);
        // CWK2-0084 SI4 追加開始
        sb.append(", sytskId = ");
        sb.append(sytskId);
        // CWK2-0084 SI4 追加終了
        // v3_1-56 追加開始
        // Ｍ系警報履歴情報
        sb.append(", keihorInfoMKei = {");
        sb.append(keihorInfoMKei);
        sb.append("}");
        // Ｂ系警報履歴情報
        sb.append(", keihorInfoBKei = {");
        sb.append(keihorInfoBKei);
        sb.append("}");
        // v3_1-56 追加終了

        return sb.toString();

    }
}

/*
 * $Log: SystemAlarmTestActReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */