package jp.co.ntt_f.ops.operation.bizcomponent.support.operatorfirstactionsupport.opefstactsptlist.update;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.taiounoticeinfowiz.TaioubunruiSysalmSetJoEnBO;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム重複チェック要求BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 富永　賢士 初版
 */
public class OpeFstActSptListUpdNoticeInfoRepeatChkReqBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListUpdNoticeInfoRepeatChkReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * アラームIDです。
     */
    private long almId = NullValueConstants.LONG_NULL;
    /**
     * 通知開始時間です。
     */
    private int almTuchiTime = NullValueConstants.INT_NULL;
    /**
     * 繰り返し通知間隔です。
     */
    private int tuchiIntv = NullValueConstants.INT_NULL;
    /**
     * 通知解除条件です。
     */
    private int tuchiKaijo = NullValueConstants.INT_NULL;
    /**
     * アラーム設定条件Enデータ（ウィザード設定条件）です。
     * （アラーム更新時のアラーム重複チェックで使用）
     */
    private TaioubunruiSysalmSetJoEnBO almChkEnWizSetData = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListUpdNoticeInfoRepeatChkReqBO() {
        super();
        almChkEnWizSetData = new TaioubunruiSysalmSetJoEnBO();
    }

    /**
     * <p>[概 要] アラームIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラームID
     */
    public long getAlmId() {
        return almId;
    }
    /**
     * <p>[概 要] アラームIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmId アラームID
     */
    public void setAlmId(long newAlmId) {
        this.almId = newAlmId;
    }
    /**
     * <p>[概 要] 通知開始時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知開始時間
     */
    public int getAlmTuchiTime() {
        return almTuchiTime;
    }
    /**
     * <p>[概 要] 通知開始時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmTuchiTime 通知開始時間
     */
    public void setAlmTuchiTime(int newAlmTuchiTime) {
        almTuchiTime = newAlmTuchiTime;
    }
    /**
     * <p>[概 要] 繰り返し通知間隔を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 繰り返し（時）をふんに換算し、繰り返し時間（分）と合算した値を設定する。</p>
     * @return 繰り返し通知間隔
     */
    public int getTuchiIntv() {
        return tuchiIntv;
    }
    /**
     * <p>[概 要] 繰り返し通知間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考]  繰り返し（時）をふんに換算し、繰り返し時間（分）と合算した値を設定する。</p>
     * @param newTuchiIntv 繰り返し通知間隔
     */
    public void setTuchiIntv(int newTuchiIntv) {
        tuchiIntv = newTuchiIntv;
    }
    /**
     * <p>[概 要] 通知解除条件を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知解除条件
     */
    public int getTuchiKaijo() {
        return tuchiKaijo;
    }
    /**
     * <p>[概 要] 通知解除条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiKaijo 通知解除条件
     */
    public void setTuchiKaijo(int newTuchiKaijo) {
        tuchiKaijo = newTuchiKaijo;
    }
    /**
     * <p>[概 要] アラーム設定条件Enデータを返します。</p>
     * <p>[詳 細] （アラーム更新時のアラーム重複チェックで使用）</p>
     * <p>[備 考] 対応分類設定条件・アラーム設定条件EnBO参照</p>
     * @return アラーム設定条件Enデータ
     */
    public TaioubunruiSysalmSetJoEnBO getAlmChkEnWizSetData() {
        return almChkEnWizSetData;
    }
    /**
     * <p>[概 要] アラーム設定条件Enデータを設定します。</p>
     * <p>[詳 細] （アラーム更新時のアラーム重複チェックで使用）</p>
     * <p>[備 考] 対応分類設定条件・アラーム設定条件EnBO参照</p>
     * @param newAlmChkEnWizSetData アラーム設定条件Enデータ
     */
    public void setAlmChkEnWizSetData(TaioubunruiSysalmSetJoEnBO newAlmChkEnWizSetData) {
        this.almChkEnWizSetData = newAlmChkEnWizSetData;
    }
}

/*
 * $Log: OpeFstActSptListUpdNoticeInfoRepeatChkReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
