package jp.co.ntt_f.ops.message.cs.support.alarm.termalarmsetup;

import java.sql.Time;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] アラーム設定のビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 李 昭連
 */
public class TermAlarmSetupBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String RCSID = "$Id: TermAlarmSetupBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF4104";

    /**
     * アラーム名称です。
     */
    private  String almNm = null;

    /**
     * 簡易起動時間です。
     */
    private Time kanniKidoMdt = null;

    /**
     * 通知時隔です。
     */
    private String tuchiIntval = null;

    /**
     * 通知時間です。
     */
    private Time tuchiMtm = null;

    /**
     * 繰り返し有効フラグです。
     */
    private int orikaeFlg = NullValueConstants.INT_NULL;

    /**
     * 通知内容です。
     */
    private String tuchiNm = null;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * アラーム種別です。
     */
    private int almSbt = NullValueConstants.INT_NULL;

    /**
     * アラーム起動フラグです。
     */
    private int almKidoFlg = NullValueConstants.INT_NULL;

    /**
     * アラーム番号です。
     */
    private long almsId = NullValueConstants.LONG_NULL;

    /**
     * 再通知有効フラグです。
     */
    private boolean redoFlg = false;

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = false;

    /**
     * 激甚フラグです。
     */
    private boolean gekijinFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TermAlarmSetupBO() {
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] アラーム種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmKidoFlg アラーム種別
     */
    public void setAlmKidoFlg(int newAlmKidoFlg) {
       almKidoFlg = newAlmKidoFlg;
    }

    /**
     * <p>[概 要] アラーム種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム種別
     */
    public int getAlmKidoFlg() {
        return almKidoFlg;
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
     * <p>[概 要] アラーム種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム種別
     */
    public int getAlmSbt() {
        return almSbt;
    }

    /**
     * <p>[概 要] 通知内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知内容
     */
    public String getTuchiNm() {
        return tuchiNm;
    }

    /**
     * <p>[概 要] 通知時隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時隔
     */
    public String getTuchiIntval() {
        return tuchiIntval;
    }

    /**
     * <p>[概 要] アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム名称
     */
    public String getAlmNm() {
        return almNm;
    }

    /**
     * <p>[概 要] 通知時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間
     */
    public Time getTuchiMtm() {
        return tuchiMtm;
    }

    /**
     * <p>[概 要] 簡易起動時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 簡易起動時間z
     */
    public Time getKanniKidoMdt() {
        return kanniKidoMdt;
    }

    /**
     * <p>[概 要] 繰り返し有効フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 繰り返し有効フラグ
     */
    public int getOrikaeFlg() {
        return orikaeFlg;
    }

    /**
     * <p>[概 要] 対応基本IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] アラーム番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return almsId アラーム番号
     */
    public long getAlmsId() {
        return almsId;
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
     * <p>[概 要] 通知時隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiIntval 通知時隔
     */
    public void setTuchiIntval(String newTuchiIntval) {
        tuchiIntval = newTuchiIntval;
    }

    /**
     * <p>[概 要] アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmName アラーム名称
     */
    public void setAlmNm(String newAlarmName) {
        almNm = newAlarmName;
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
     * <p>[概 要]簡易起動時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKanniKidoMdt 簡易起動時間
     */
    public void setKanniKidoMdt(Time newKanniKidoMdt) {
        kanniKidoMdt = newKanniKidoMdt;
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
     * <p>[概 要] 対応IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] アラーム番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmsId アラーム番号
     */
    public void setAlmsId(long newAlmsId) {
        almsId = newAlmsId;
    }

    /**
     * <p>[概 要] 再通知有効フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再通知有効フラグ
     */
    public boolean getRedoFlg() {
        return redoFlg;
    }

    /**
     * <p>[概 要] 再通知有効フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlg 再通知有効フラグ
     */
    public void setRedoFlg(boolean newFlg) {
        redoFlg = newFlg;
    }

    /**
     * <p>[概 要] 初期表示フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期表示フラグ
     */
    public boolean getInitFlg() {
        return initFlg;
    }

    /**
     * <p>[概 要] 初期表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlg 初期表示フラグ
     */
    public void setInitFlg(boolean newFlg) {
        initFlg = newFlg;
    }

    /**
     * <p>[概 要] 激甚フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚フラグ
     */
    public boolean isGekijinFlg() {
        return gekijinFlg;
    }

    /**
     * <p>[概 要] 激甚フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlg 激甚フラグ
     */
    public void setGekijinFlg(boolean newFlg) {
        gekijinFlg = newFlg;
    }
}

/*
 * $Log: TermAlarmSetupBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
