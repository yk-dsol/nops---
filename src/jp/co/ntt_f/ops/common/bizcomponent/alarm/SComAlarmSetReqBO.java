package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.sql.Time;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] アラーム設定テーブル登録/更新時のリクエストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class SComAlarmSetReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAlarmSetReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * アラーム設定IDです。
     */
    private long almsId = NullValueConstants.LONG_NULL;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * アラーム種別です。
     */
    private int almSbt = NullValueConstants.INT_NULL;

    /**
     * アラーム名称です。
     */
    private String almNm;

    /**
     * アラーム起動設定フラグです。
     */
    private int almKidoFlg = NullValueConstants.INT_NULL;

    /**
     * 警報内容CDです。
     */
    private int keihouCd = NullValueConstants.INT_NULL;

    /**
     * 警報種別CDです。
     */
    private int keihousbtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別CDです。
     */
    private int keihouSibtCd = NullValueConstants.INT_NULL;

    /**
     * 警報識別詳細CDです。
     */
    private int keihouSistCd = NullValueConstants.INT_NULL;

    /**
     * 進捗状況区分CD(起動)です。
     */
    private int sincyokuSCd = NullValueConstants.INT_NULL;

    /**
     * 開始･完了フラグ(起動)です。
     */
    private int stEdSFlg = NullValueConstants.INT_NULL;

    /**
     * 進捗状況区分CD(解除)です。
     */
    private int sincyokuECd = NullValueConstants.INT_NULL;

    /**
     * 開始･完了フラグ(解除)です。
     */
    private int stEdEFlg = NullValueConstants.INT_NULL;

    /**
     * タイマ起動日時です。
     */
    private Time kanniKidoMdt;

    /**
     * 通知間隔です。
     */
    private String tuchiIntval;

    /**
     * 通知時間です。
     */
    private Time tuchiMtm;

    /**
     * 繰り返し有効フラグです。
     */
    private int orikaeFlg = NullValueConstants.INT_NULL;

    /**
     * 通知端末です。
     */
    private int termTuchi = NullValueConstants.INT_NULL;

    /**
     * 端末管理IDです。
     */
    private String termId;

    /**
     * 通知内容です。
     */
    private String tuchiNm;

    /**
     * タスクIDです。
     */
    private String taskId;

    /**
     * サーバ管理IDです。
     */
    private long servermId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComAlarmSetReqBO() {
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 電文共通項目のみコピーします。
     *            また、発生時刻を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public SComAlarmSetReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] アラーム設定IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム設定ID
     */
    public long getAlmsId() {
        return almsId;
    }

    /**
     * <p>[概 要] アラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmsId アラーム設定ID
     */
    public void setAlmsId(long newAlmsId) {
        almsId = newAlmsId;
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] アラーム種別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム種別
     */
    public int getAlmSbt() {
        return almSbt;
    }

    /**
     * <p>[概 要] アラーム種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmSbt アラーム種別
     */
    public void setAlmSbt(int newAlmSbt) {
        almSbt = newAlmSbt;
    }

    /**
     * <p>[概 要] アラーム名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称
     */
    public String getAlmNm() {
        return almNm;
    }

    /**
     * <p>[概 要] アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmNm アラーム名称
     */
    public void setAlmNm(String newAlmNm) {
        almNm = newAlmNm;
    }

    /**
     * <p>[概 要] アラーム起動設定フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム起動設定フラグ
     */
    public int getAlmKidoFlg() {
        return almKidoFlg;
    }

    /**
     * <p>[概 要] アラーム起動設定フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmKidoFlg アラーム起動設定フラグ
     */
    public void setAlmKidoFlg(int newAlmKidoFlg) {
        almKidoFlg = newAlmKidoFlg;
    }

    /**
     * <p>[概 要] 警報種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別CD
     */
    public int getKeihousbtCd() {
        return keihousbtCd;
    }

    /**
     * <p>[概 要] 警報種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtCd 警報種別CD
     */
    public void setKeihousbtCd(int newKeihousbtCd) {
        keihousbtCd = newKeihousbtCd;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(起動)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 進捗状況区分CD(起動)
     */
    public int getSincyokuSCd() {
        return sincyokuSCd;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(起動)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSincyokuSCd 進捗状況区分CD(起動)
     */
    public void setSincyokuSCd(int newSincyokuSCd) {
        sincyokuSCd = newSincyokuSCd;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(起動)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始･完了フラグ(起動)
     */
    public int getStEdSFlg() {
        return stEdSFlg;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(起動)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStEdSFlg 開始･完了フラグ(起動)
     */
    public void setStEdSFlg(int newStEdSFlg) {
        stEdSFlg = newStEdSFlg;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(解除)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 進捗状況区分CD(解除)
     */
    public int getSincyokuECd() {
        return sincyokuECd;
    }

    /**
     * <p>[概 要] 進捗状況区分CD(解除)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSincyokuECd 進捗状況区分CD(解除)
     */
    public void setSincyokuECd(int newSincyokuECd) {
        sincyokuECd = newSincyokuECd;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(解除)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 開始･完了フラグ(解除)
     */
    public int getStEdEFlg() {
        return stEdEFlg;
    }

    /**
     * <p>[概 要] 開始･完了フラグ(解除)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStEdEFlg 開始･完了フラグ(解除)
     */
    public void setStEdEFlg(int newStEdEFlg) {
        stEdEFlg = newStEdEFlg;
    }

    /**
     * <p>[概 要] タイマ起動日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマ起動日時
     */
    public Time getKanniKidoMdt() {
        return kanniKidoMdt;
    }

    /**
     * <p>[概 要] タイマ起動日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniKidoMdt タイマ起動日時
     */
    public void setKanniKidoMdt(Time newKanniKidoMdt) {
        kanniKidoMdt = newKanniKidoMdt;
    }

    /**
     * <p>[概 要] 通知間隔を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知間隔
     */
    public String getTuchiIntval() {
        return tuchiIntval;
    }

    /**
     * <p>[概 要] 通知間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiIntval 通知間隔
     */
    public void setTuchiIntval(String newTuchiIntval) {
        tuchiIntval = newTuchiIntval;
    }

    /**
     * <p>[概 要] 通知時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間
     */
    public Time getTuchiMtm() {
        return tuchiMtm;
    }

    /**
     * <p>[概 要] 通知時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiMtm 通知時間
     */
    public void setTuchiMtm(Time newTuchiMtm) {
        tuchiMtm = newTuchiMtm;
    }

    /**
     * <p>[概 要] 繰り返し有効フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し有効フラグ
     */
    public int getOrikaeFlg() {
        return orikaeFlg;
    }

    /**
     * <p>[概 要] 繰り返し有効フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOrikaeFlg 繰り返し有効フラグ
     */
    public void setOrikaeFlg(int newOrikaeFlg) {
        orikaeFlg = newOrikaeFlg;
    }

    /**
     * <p>[概 要] 通知端末を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末
     */
    public int getTermTuchi() {
        return termTuchi;
    }

    /**
     * <p>[概 要] 通知端末を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermTuchi 通知端末
     */
    public void setTermTuchi(int newTermTuchi) {
        termTuchi = newTermTuchi;
    }

    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ID
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] 通知内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容
     */
    public String getTuchiNm() {
        return tuchiNm;
    }

    /**
     * <p>[概 要] 通知内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiNm 通知内容
     */
    public void setTuchiNm(String newTuchiNm) {
        tuchiNm = newTuchiNm;
    }

    /**
     * <p>[概 要] タスクIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タスクID
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * <p>[概 要] タスクIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaskId タスクID
     */
    public void setTaskId(String newTaskId) {
        taskId = newTaskId;
    }

    /**
     * <p>[概 要] サーバ管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ID
     */
    public long getServermId() {
        return servermId;
    }

    /**
     * <p>[概 要] サーバ管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServermId サーバ管理ID
     */
    public void setServermId(long newServermId) {
        servermId = newServermId;
    }

    /**
     * <p>[概 要] 警報内容CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容CD
     */
    public int getKeihouCd() {
        return keihouCd;
    }

    /**
     * <p>[概 要] 警報内容CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouCd 警報内容CD
     */
    public void setKeihouCd(int newKeihouCd) {
        keihouCd = newKeihouCd;
    }

    /**
     * <p>[概 要] 警報識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別CD
     */
    public int getKeihouSibtCd() {
        return keihouSibtCd;
    }

    /**
     * <p>[概 要] 警報識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSibtCd 警報識別CD
     */
    public void setKeihouSibtCd(int newKeihouSibtCd) {
        keihouSibtCd = newKeihouSibtCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報識別詳細CD
     */
    public int getKeihouSistCd() {
        return keihouSistCd;
    }

    /**
     * <p>[概 要] 警報識別詳細CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouSistCd 警報識別詳細CD
     */
    public void setKeihouSistCd(int newKeihouSistCd) {
        keihouSistCd = newKeihouSistCd;
    }
}

/*
 * $Log: SComAlarmSetReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
