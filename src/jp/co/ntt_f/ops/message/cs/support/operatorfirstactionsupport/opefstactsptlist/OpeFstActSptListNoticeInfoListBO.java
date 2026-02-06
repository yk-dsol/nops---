package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.opefstactsptlist;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] アラーム条件一覧リストBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/21 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/21 胡　佳平  初版
 */
public class OpeFstActSptListNoticeInfoListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListNoticeInfoListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";
    /**
     * アラームＩＤです。
     */
    private long almID = NullValueConstants.LONG_NULL;
    /**
     * アラーム名称です。
     */
    private String almNm = null;
    /**
     * アラーム優先度です。
     */
    private int almYusen = NullValueConstants.INT_NULL;
    /**
     * 連絡先です。
     */
    private String renrakuNm = null;
    /**
     * アラーム内容です。
     */
    private String almNaiyo = null;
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
     * 通知端末種別です。
     */
    private int termTuchi = NullValueConstants.INT_NULL;
    /**
     * 通知開始時間（表示）です。
     */
    private String almTuchiTimeDisp = null;
    /**
     * 繰り返し通知間隔（表示）です。
     */
    private String tuchiIntvDisp = null;
    /**
     * 通知解除条件（表示）です。
     */
    private String tuchiKaijoDisp = null;
    /**
     * 通知端末種別（表示）です。
     */
    private String termTuchiDisp = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptListNoticeInfoListBO() {
        super();
    }

    /**
     * <p>[概 要] アラームＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラームＩＤ
     */
    public long getAlmID() {
        return almID;
    }
    /**
     * <p>[概 要] アラームＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmID アラームＩＤ
     */
    public void setAlmID(long newAlmID) {
        almID = newAlmID;
    }
    /**
     * <p>[概 要] アラーム内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 通知開始時間（時）を分に換算し、通知開始時間（分）と合算した値を設定する。</p>
     * <p>　　　　0分は即時通知を表る</p>
     * @return アラーム内容
     */
    public String getAlmNaiyo() {
        return almNaiyo;
    }
    /**
     * <p>[概 要] アラーム内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 通知開始時間（時）を分に換算し、通知開始時間（分）と合算した値を設定する。</p>
     * <p>　　　　0分は即時通知を表る</p>
     * @param newAlmNaiyo アラーム内容
     */
    public void setAlmNaiyo(String newAlmNaiyo) {
        almNaiyo = newAlmNaiyo;
    }
    /**
     * <p>[概 要] アラーム名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 通知開始時間（時）を分に換算し、通知開始時間（分）と合算した値を設定する。</p>
     * @return アラーム名称
     */
    public String getAlmNm() {
        return almNm;
    }
    /**
     * <p>[概 要] アラーム名称を設定します。</p>
     * <p>[詳 細] 特にありません。</psetAlmTuchiTimeDisp>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmNm アラーム名称
     */
    public void setAlmNm(String newAlmNm) {
        almNm = newAlmNm;
    }
    /**
     * <p>[概 要] アラーム優先度を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム優先度
     */
    public int getAlmYusen() {
        return almYusen;
    }
    /**
     * <p>[概 要] アラーム優先度を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmYusen アラーム優先度
     */
    public void setAlmYusen(int newAlmYusen) {
        almYusen = newAlmYusen;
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
     * <p>[概 要] 連絡先を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先
     */
    public String getRenrakuNm() {
        return renrakuNm;
    }
    /**
     * <p>[概 要] 連絡先を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuNm 連絡先
     */
    public void setRenrakuNm(String newRenrakuNm) {
        renrakuNm = newRenrakuNm;
    }
    /**
     * <p>[概 要] 通知端末種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末種別
     */
    public int getTermTuchi() {
        return termTuchi;
    }
    /**
     * <p>[概 要] 通知端末種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermTuchi 通知端末種別
     */
    public void setTermTuchi(int newTermTuchi) {
        termTuchi = newTermTuchi;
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
     * <p>[概 要] 通知開始時間（表示）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知開始時間（表示）
     */
    public String getAlmTuchiTimeDisp() {
        return almTuchiTimeDisp;
    }
    /**
     * <p>[概 要] 通知開始時間（表示）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmTuchiTimeDisp 通知開始時間（表示）
     */
    public void setAlmTuchiTimeDisp(String newAlmTuchiTimeDisp) {
        this.almTuchiTimeDisp = newAlmTuchiTimeDisp;
    }
    /**
     * <p>[概 要] 通知端末種別（表示）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知端末種別（表示）
     */
    public String getTermTuchiDisp() {
        return termTuchiDisp;
    }
    /**
     * <p>[概 要] 通知端末種別（表示）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermTuchiDisp 通知端末種別（表示）
     */
    public void setTermTuchiDisp(String newTermTuchiDisp) {
        this.termTuchiDisp = newTermTuchiDisp;
    }
    /**
     * <p>[概 要] 繰り返し通知間隔（表示）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 繰り返し（時）をふんに換算し、繰り返し時間（分）と合算した値を設定する。</p>
     * @return 繰り返し通知間隔（表示）
     */
    public String getTuchiIntvDisp() {
        return tuchiIntvDisp;
    }
    /**
     * <p>[概 要] 繰り返し通知間隔（表示）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考]  繰り返し（時）をふんに換算し、繰り返し時間（分）と合算した値を設定する。</p>
     * @param newTuchiIntvDisp 繰り返し通知間隔（表示）
     */
    public void setTuchiIntvDisp(String newTuchiIntvDisp) {
        this.tuchiIntvDisp = newTuchiIntvDisp;
    }
    /**
     * <p>[概 要] 通知解除条件（表示）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知解除条件（表示）
     */
    public String getTuchiKaijoDisp() {
        return tuchiKaijoDisp;
    }
    /**
     * <p>[概 要] 通知解除条件（表示）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiKaijoDisp 通知解除条件（表示）
     */
    public void setTuchiKaijoDisp(String newTuchiKaijoDisp) {
        this.tuchiKaijoDisp = newTuchiKaijoDisp;
    }
    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {
        StringBuffer sb = new StringBuffer("");
        sb.append(super.toString());
        sb.append(", ");                                   //
        sb.append("almID = ");                             //
        sb.append(almID);                                  // アラームID
        sb.append(", ");                                   //
        sb.append("almNm = ");                             //
        sb.append(almNm);                                  // アラーム名称
        sb.append(", ");                                   //
        sb.append("almYusen = ");                          //
        sb.append(almYusen);                               // アラーム優先度
        sb.append(", ");                                   //
        sb.append("renrakuNm = ");                         //
        sb.append(renrakuNm);                              // 連絡先
        sb.append(", ");                                   //
        sb.append("almNaiyo = ");                          //
        sb.append(almNaiyo);                               // アラーム内容
        sb.append(", ");                                   //
        sb.append("almTuchiTime = ");                      //
        sb.append(almTuchiTime);                           // 通知開始時間
        sb.append(", ");                                   //
        sb.append("tuchiIntv = ");                         //
        sb.append(tuchiIntv);                              // 繰り返し通知間隔
        sb.append(", ");                                   //
        sb.append("tuchiKaijo = ");                        //
        sb.append(tuchiKaijo);                             // 通知解除条件
        sb.append(", ");                                   //
        sb.append("termTuchi = ");                         //
        sb.append(termTuchi);                              // 通知端末種別
        sb.append(", ");                                   //
        sb.append("almTuchiTimeDisp = ");                  //
        sb.append(almTuchiTimeDisp);                       // 通知開始時間（表示）
        sb.append(", ");                                   //
        sb.append("tuchiIntvDisp = ");                     //
        sb.append(tuchiIntvDisp);                          // 繰り返し通知間隔（表示）
        sb.append(", ");                                   //
        sb.append("tuchiKaijoDisp = ");                    //
        sb.append(tuchiKaijoDisp);                         // 通知解除条件（表示）
        sb.append(", ");                                   //
        sb.append("termTuchiDisp = ");                     //
        sb.append(termTuchiDisp);                          // 通知端末種別（表示）
        return sb.toString();
    }
}
