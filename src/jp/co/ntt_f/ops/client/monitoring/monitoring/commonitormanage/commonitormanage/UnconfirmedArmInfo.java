package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Date;
// CW22-0126SI 削除行
// import java.util.List;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.KeihoSibtJudge;
//v2_2-18 追加行
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
// CW22-0126SI 追加開始
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;
// CW22-0126SI 追加終了

/**
 * <p>[概 要] 未確認警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/01 CWK2-0088 FC 対応。
 * <p>[履 歴] 2007/01/17 v2_2-18 変更。</p>
 * <p>[履 歴] 2007/02/23 v2_2-18 変更。</p>
 * <p>[履 歴] 2007/03/01 CW22-0126 SI バグ対応</p>
 * <p>[履 歴] 2007/04/12 CW22-0308 SI バグ対応</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/06/01 原口 雅則 CWK2-0088 FC 対応
 * @author 2007/01/17 金 鍾煥 v2_2-18 変更
 * @author 2007/02/23 方 頴慧 v2_2-18 変更
 * @author 2007/03/01 金 鍾煥 CW22-0126SI 対応
 * @author 2007/04/12 原口 雅則 CW22-0308 SI 対応
 */
public final class UnconfirmedArmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UnconfirmedArmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * SMJ(発生)件数です。
     */
    private int smjGenCnt = 0;

    /**
     * SMJ(復旧)件数です。
     */
    private int smjRestCnt = 0;

    /**
     * MJ(発生)件数です。
     */
    private int mjGenCnt = 0;

    /**
     * MJ(復旧)件数です。
     */
    private int mjRestCnt = 0;

    /**
     * MN(発生)件数です。
     */
    private int mnGenCnt = 0;

    /**
     * MN(復旧)件数です。
     */
    private int mnRestCnt = 0;

    /**
     * ST(発生)件数です。
     */
    private int stGenCnt = 0;

    /**
     * ST(復旧)件数です。
     */
    private int stRestCnt = 0;

    /**
     * 通信異常(発生)件数です。
     */
    private int commtrblGenCnt = 0;

    /**
     * 通信異常(復旧)件数です。
     */
    private int commtrblRestCnt = 0;

    /**
     * 停電(発生)件数です。
     */
    private int powerfailGenCnt = 0;

    /**
     * 停電(復旧)件数です。
     */
    private int powerfailRestCnt = 0;

    /**
     * 警報発生日時です。
     */
    private Date alarmGenDt;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UnconfirmedArmInfo() {
    }

    /**
     * <p>[概 要] 通信異常(発生)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常(発生)件数
     */
    public int getCommtrblGenCnt() {
        return this.commtrblGenCnt;
    }

    /**
     * <p>[概 要] 通信異常(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommtrblGenCnt 通信異常(発生)件数
     */
    public void setCommtrblGenCnt(int newCommtrblGenCnt) {
        this.commtrblGenCnt = newCommtrblGenCnt;
    }

    /**
     * <p>[概 要] 通信異常(発生)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decCommtrblGenCnt() {
        if (commtrblGenCnt > 0) {
            this.commtrblGenCnt--;
        }
    }

    /**
     * <p>[概 要] 通信異常(発生)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incCommtrblGenCnt() {
        this.commtrblGenCnt++;
    }

    /**
     * <p>[概 要] 通信異常(復旧)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常(復旧)件数
     */
    public int getCommtrblRestCnt() {
        return this.commtrblRestCnt;
    }

    /**
     * <p>[概 要] 通信異常(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommtrblRestCnt 通信異常(復旧)件数
     */
    public void setCommtrblRestCnt(int newCommtrblRestCnt) {
        this.commtrblRestCnt = newCommtrblRestCnt;
    }

    /**
     * <p>[概 要] 通信異常(復旧)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decCommtrblRestCnt() {
        if (commtrblRestCnt > 0) {
            this.commtrblRestCnt--;
        }
    }

    /**
     * <p>[概 要] 通信異常(復旧)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incCommtrblRestCnt() {
        this.commtrblRestCnt++;
    }

    /**
     * <p>[概 要] MJ(発生)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MJ(発生)件数
     */
    public int getMjGenCnt() {
        return this.mjGenCnt;
    }

    /**
     * <p>[概 要] MJ(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjGenCnt MJ(発生)件数
     */
    public void setMjGenCnt(int newMjGenCnt) {
        this.mjGenCnt = newMjGenCnt;
    }

    /**
     * <p>[概 要] MJ(発生)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decMjGenCnt() {
        if (mjGenCnt > 0) {
            this.mjGenCnt--;
        }
    }

    /**
     * <p>[概 要] MJ(発生)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incMjGenCnt() {
        this.mjGenCnt++;
    }

    /**
     * <p>[概 要] MJ(復旧)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MJ(復旧)件数
     */
    public int getMjRestCnt() {
        return this.mjRestCnt;
    }

    /**
     * <p>[概 要] MJ(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjRestCnt MJ(復旧)件数
     */
    public void setMjRestCnt(int newMjRestCnt) {
        this.mjRestCnt = newMjRestCnt;
    }

    /**
     * <p>[概 要] MJ(復旧)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decMjRestCnt() {
        if (mjRestCnt > 0) {
            this.mjRestCnt--;
        }
    }

    /**
     * <p>[概 要] MJ(復旧)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incMjRestCnt() {
        this.mjRestCnt++;
    }

    /**
     * <p>[概 要] MN(発生)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MN(発生)件数
     */
    public int getMnGenCnt() {
        return this.mnGenCnt;
    }

    /**
     * <p>[概 要] MN(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnGenCnt MN(発生)件数
    */
    public void setMnGenCnt(int newMnGenCnt) {
        this.mnGenCnt = newMnGenCnt;
    }

    /**
     * <p>[概 要] MN(発生)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decMnGenCnt() {
        if (mnGenCnt > 0) {
            this.mnGenCnt--;
        }
    }

    /**
     * <p>[概 要] MN(発生)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incMnGenCnt() {
        this.mnGenCnt++;
    }

    /**
     * <p>[概 要] MN(復旧)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MN(復旧)件数
     */
    public int getMnRestCnt() {
        return this.mnRestCnt;
    }

    /**
     * <p>[概 要] MN(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnRestCnt MN(復旧)件数
     */
    public void setMnRestCnt(int newMnRestCnt) {
        this.mnRestCnt = newMnRestCnt;
    }

    /**
     * <p>[概 要] MN(復旧)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decMnRestCnt() {
        if (mnRestCnt > 0) {
            this.mnRestCnt--;
        }
    }

    /**
     * <p>[概 要] MN(復旧)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incMnRestCnt() {
        this.mnRestCnt++;
    }

    /**
     * <p>[概 要] 停電(発生)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(発生)件数
     */
    public int getPowerfailGenCnt() {
        return this.powerfailGenCnt;
    }

    /**
     * <p>[概 要] 停電(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfailGenCnt 停電(発生)件数
     */
    public void setPowerfailGenCnt(int newPowerfailGenCnt) {
        this.powerfailGenCnt = newPowerfailGenCnt;
    }

    /**
     * <p>[概 要] 停電(発生)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decPowerfailGenCnt() {
        if (powerfailGenCnt > 0) {
            this.powerfailGenCnt--;
        }
    }

    /**
     * <p>[概 要] 停電(発生)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incPowerfailGenCnt() {
        this.powerfailGenCnt++;
    }

    /**
     * <p>[概 要] 停電(復旧)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(復旧)件数
     */
    public int getPowerfailRestCnt() {
        return this.powerfailRestCnt;
    }

    /**
     * <p>[概 要] 停電(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerfailRestCnt 停電(復旧)件数
     */
    public void setPowerfailRestCnt(int newPowerfailRestCnt) {
        this.powerfailRestCnt = newPowerfailRestCnt;
    }

    /**
     * <p>[概 要] 停電(復旧)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decPowerfailRestCnt() {
        if (powerfailRestCnt > 0) {
            this.powerfailRestCnt--;
        }
    }

    /**
     * <p>[概 要] 停電(復旧)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incPowerfailRestCnt() {
        this.powerfailRestCnt++;
    }

    /**
     * <p>[概 要] SMJ(発生)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SMJ(発生)件数
     */
    public int getSmjGenCnt() {
        return this.smjGenCnt;
    }

    /**
     * <p>[概 要] SMJ(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjGenCnt SMJ(発生)件数
     */
    public void setSmjGenCnt(int newSmjGenCnt) {
        this.smjGenCnt = newSmjGenCnt;
    }

    /**
     * <p>[概 要] SMJ(発生)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decSmjGenCnt() {
        if (smjGenCnt > 0) {
            this.smjGenCnt--;
        }
    }

    /**
     * <p>[概 要] SMJ(発生)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSmjGenCnt() {
        this.smjGenCnt++;
    }

    /**
     * <p>[概 要] SMJ(復旧)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SMJ(復旧)件数
     */
    public int getSmjRestCnt() {
        return this.smjRestCnt;
    }

    /**
     * <p>[概 要] SMJ(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjRestCnt SMJ(復旧)件数
     */
    public void setSmjRestCnt(int newSmjRestCnt) {
        this.smjRestCnt = newSmjRestCnt;
    }

    /**
     * <p>[概 要] SMJ(復旧)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decSmjRestCnt() {
        if (smjRestCnt > 0) {
            this.smjRestCnt--;
        }
    }

    /**
     * <p>[概 要] SMJ(復旧)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSmjRestCnt() {
        this.smjRestCnt++;
    }

    /**
     * <p>[概 要] ST(発生)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ST(発生)件数
     */
    public int getStGenCnt() {
        return this.stGenCnt;
    }

    /**
     * <p>[概 要] ST(発生)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStGenCnt ST(発生)件数
     */
    public void setStGenCnt(int newStGenCnt) {
        this.stGenCnt = newStGenCnt;
    }

    /**
     * <p>[概 要] ST(発生)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decStGenCnt() {
        if (stGenCnt > 0) {
            this.stGenCnt--;
        }
    }

    /**
     * <p>[概 要] ST(発生)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incStGenCnt() {
        this.stGenCnt++;
    }

    /**
     * <p>[概 要] ST(復旧)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ST(復旧)件数
     */
    public int getStRestCnt() {
        return this.stRestCnt;
    }

    /**
     * <p>[概 要] ST(復旧)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStRestCnt ST(復旧)件数
     */
    public void setStRestCnt(int newStRestCnt) {
        this.stRestCnt = newStRestCnt;
    }

    /**
     * <p>[概 要] ST(復旧)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decStRestCnt() {
        if (stRestCnt > 0) {
            this.stRestCnt--;
        }
    }

    /**
     * <p>[概 要] ST(復旧)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incStRestCnt() {
        this.stRestCnt++;
    }

    /**
     * <p>[概 要] 警報発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報発生日時
     */
    public Date getAlarmGenDt() {
        return this.alarmGenDt;
    }

    /**
     * <p>[概 要] 警報発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlarmGenDt 警報発生日時
     */
    public void setAlarmGenDt(Date newAlarmGenDt) {
        this.alarmGenDt = newAlarmGenDt;
    }

    /**
     * <p>[概 要] 発生情報の各項目を加算します。</p>
     * <p>[詳 細] 警報種別に該当する項目の件数を加算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihousbtCd 警報種別CD
     */
    public void incrementGen(int keihousbtCd) {

        // 警報種別CD判定
        if (KeihoSibtJudge.isSMJ(keihousbtCd)) {
            // SMJの場合、SMJ(発生)加算
            incSmjGenCnt();
        } else if (KeihoSibtJudge.isMJ(keihousbtCd)) {
            // MJの場合、MJ(発生)加算
            incMjGenCnt();
        } else if (KeihoSibtJudge.isMN(keihousbtCd)) {
            // MNの場合、MN(発生)加算
            incMnGenCnt();
        } else if (KeihoSibtJudge.isST(keihousbtCd)) {
            // STの場合、ST(発生)加算
            incStGenCnt();
        } else if (KeihoSibtJudge.isCommTrouble(keihousbtCd)) {
            // 通信異常の場合、通信異常(発生)加算
            incCommtrblGenCnt();
        //v2_2-18 削除開始
        // } else if (KeihoSibtJudge.isPowerFailure(keihousbtCd)) {
        //     // 停電の場合、停電(発生)加算
        //     incPowerfailGenCnt();
        //v2_2-18 削除終了
        }

    }

    /**
     * <p>[概 要] 発生情報の各項目を減算します。</p>
     * <p>[詳 細] 警報種別に該当する項目の件数を減算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihousbtCd 警報種別CD
     */
    public void decrementGen(int keihousbtCd) {

        // 警報種別CD判定
        if (KeihoSibtJudge.isSMJ(keihousbtCd)) {
            // SMJの場合、SMJ(発生)減算
            decSmjGenCnt();
        } else if (KeihoSibtJudge.isMJ(keihousbtCd)) {
            // MJの場合、MJ(発生)減算
            decMjGenCnt();
        } else if (KeihoSibtJudge.isMN(keihousbtCd)) {
            // MNの場合、MN(発生)減算
            decMnGenCnt();
        } else if (KeihoSibtJudge.isST(keihousbtCd)) {
            // STの場合、ST(発生)減算
            decStGenCnt();
        } else if (KeihoSibtJudge.isCommTrouble(keihousbtCd)) {
            // 通信異常の場合、通信異常(発生)減算
            decCommtrblGenCnt();
        //v2_2-18 削除開始
        // } else if (KeihoSibtJudge.isPowerFailure(keihousbtCd)) {
        //     // 停電の場合、停電(発生)減算
        //     decPowerfailGenCnt();
        //v2_2-18 削除終了
        }

        if (!isExistsThis()) {
            // 警報が全て0件になったら、警報発生日時クリア
            setAlarmGenDt(null);
        }
    }

    /**
     * <p>[概 要] 復旧情報の各項目を加算します。</p>
     * <p>[詳 細] 警報種別に該当する項目の件数を加算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihousbtCd 警報種別CD
     */
    public void incrementRest(int keihousbtCd) {

        // 警報種別CD判定
        if (KeihoSibtJudge.isSMJ(keihousbtCd)) {
            // SMJの場合、SMJ(復旧)加算
            incSmjRestCnt();
        } else if (KeihoSibtJudge.isMJ(keihousbtCd)) {
            // MJの場合、MJ(復旧)加算
            incMjRestCnt();
        } else if (KeihoSibtJudge.isMN(keihousbtCd)) {
            // MNの場合、MN(復旧)加算
            incMnRestCnt();
        } else if (KeihoSibtJudge.isST(keihousbtCd)) {
            // STの場合、ST(復旧)加算
            incStRestCnt();
        } else if (KeihoSibtJudge.isCommTrouble(keihousbtCd)) {
            // 通信異常の場合、通信異常(復旧)加算
            incCommtrblRestCnt();
        //v2_2-18 削除開始
        // } else if (KeihoSibtJudge.isPowerFailure(keihousbtCd)) {
        //     // 停電の場合、停電(復旧)加算
        //     incPowerfailRestCnt();
        //v2_2-18 削除終了
        }

    }

    /**
     * <p>[概 要] 復旧情報の各項目を減算します。</p>
     * <p>[詳 細] 警報種別に該当する項目の件数を減算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihousbtCd 警報種別CD
     */
    public void decrementRest(int keihousbtCd) {

        // 警報種別CD判定
        if (KeihoSibtJudge.isSMJ(keihousbtCd)) {
            // SMJの場合、SMJ(復旧)減算
            decSmjRestCnt();
        } else if (KeihoSibtJudge.isMJ(keihousbtCd)) {
            // MJの場合、MJ(復旧)減算
            decMjRestCnt();
        } else if (KeihoSibtJudge.isMN(keihousbtCd)) {
            // MNの場合、MN(復旧)減算
            decMnRestCnt();
        } else if (KeihoSibtJudge.isST(keihousbtCd)) {
            // STの場合、ST(復旧)減算
            decStRestCnt();
        } else if (KeihoSibtJudge.isCommTrouble(keihousbtCd)) {
            // 通信異常の場合、通信異常(復旧)減算
            decCommtrblRestCnt();
        //v2_2-18 削除開始
        // } else if (KeihoSibtJudge.isPowerFailure(keihousbtCd)) {
        //     // 停電の場合、停電(復旧)減算
        //     decPowerfailRestCnt();
        //v2_2-18 削除終了
        }

        if (!isExistsThis()) {
            // 警報が全て0件になったら、警報発生日時クリア
            setAlarmGenDt(null);
        }

    }

    /**
     * <p>[概 要] 警報が存在しているかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 存在している場合true
     */
    public boolean isExistsThis() {
        if (isExistsGen() || isExistsRest()) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 発生警報が存在しているか判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 存在している場合true
     */
    private boolean isExistsGen() {
        //v2_2-18 変更開始
        //if ((smjGenCnt + mjGenCnt + mnGenCnt + stGenCnt + commtrblGenCnt + powerfailGenCnt)
        if ((smjGenCnt + mjGenCnt + mnGenCnt + stGenCnt + commtrblGenCnt)
        //v2_2-18 変更終了
                == 0) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 復旧警報が存在しているか判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 存在している場合true
     */
    private boolean isExistsRest() {
        //v2_2-18 変更開始
        //if ((smjRestCnt + mjRestCnt + mnRestCnt + stRestCnt + commtrblRestCnt + powerfailRestCnt)
        if ((smjRestCnt + mjRestCnt + mnRestCnt + stRestCnt + commtrblRestCnt)
        //v2_2-18 変更終了
                == 0) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] ＳＭＪ警報が存在しているか判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0088 FC 対応により追加。</p>
     * @return 存在している場合 true
     */
    public boolean isSmj() {
        return (smjGenCnt + smjRestCnt != 0);
    }

    /**
     * <p>[概 要] 停電警報が存在しているか判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-18 により追加</p>
     * @return 存在している場合 true
     */
    public boolean isPowerfailExists() {
        return (powerfailGenCnt + powerfailRestCnt != 0);
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // SMJ(発生)件数
        sb.append("smjGenCnt = ");
        sb.append(smjGenCnt);
        // SMJ(復旧)件数
        sb.append(", smjRestCnt = ");
        sb.append(smjRestCnt);
        // MJ(発生)件数
        sb.append(", mjGenCnt = ");
        sb.append(mjGenCnt);
        // MJ(復旧)件数
        sb.append(", mjRestCnt = ");
        sb.append(mjRestCnt);
        // MN(発生)件数
        sb.append(", mnGenCnt = ");
        sb.append(mnGenCnt);
        // MN(復旧)件数
        sb.append(", mnRestCnt = ");
        sb.append(mnRestCnt);
        // ST(発生)件数
        sb.append(", stGenCnt = ");
        sb.append(stGenCnt);
        // ST(復旧)件数
        sb.append(", StRestCnt = ");
        sb.append(stRestCnt);
        // 通信異常(発生)件数
        sb.append(", commtrblGenCnt = ");
        sb.append(commtrblGenCnt);
        // 通信異常(復旧)件数
        sb.append(", commtrblRestCnt = ");
        sb.append(commtrblRestCnt);
        // 停電(発生)件数
        sb.append(", powerfailGenCnt = ");
        sb.append(powerfailGenCnt);
        // 停電(復旧)件数
        sb.append(", powerfailRestCnt = ");
        sb.append(powerfailRestCnt);
        // 警報発生日時
        sb.append(", alarmGenDt = ");
        sb.append(alarmGenDt);

        return sb.toString();
    }

    /**
     * <p>[概 要] 未確認情報（停電）件数カウント処理を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/29 v2_2-18 追加</p>
     * <p>[履 歴] 2007/03/05 CW22-0126SI対応により削除</p>
     * @param billInfo ビル情報
     */
    //public void powerfailCount(BillInfo billInfo){
    //    // 未確認警報情報の停電カウントの初期化処理
    //    setPowerfailGenCnt(0);
    //    setPowerfailRestCnt(0);
    //
    //    // ビル停電管理リストの取得
    //    List powerfailList = billInfo.getPowerfailInfoList();
    //
    //    // ビル停電管理情報の宣言
    //    PowerfailInfo powerfailInfo = null;
    //
    //    for (int i = 0; i < powerfailList.size(); i++) {
    //        powerfailInfo = (PowerfailInfo)powerfailList.get(i);
    //
    //        // ビル停電管理情報・初回発生確認フラグ＝未確認
    //        if (powerfailInfo.getFirstGenFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
    //            incPowerfailGenCnt();
    //        }
    //
    //        // ビル停電管理情報・初回復旧確認フラグ＝未確認
    //        if (powerfailInfo.getFirstRestFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
    //            incPowerfailRestCnt();
    //        }
    //
    //        // ビル停電管理情報・最新発生確認フラグ＝未確認
    //        if (powerfailInfo.getLatestGenFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
    //            incPowerfailGenCnt();
    //        }
    //
    //        // ビル停電管理情報・最新復旧確認フラグ＝未確認
    //        if (powerfailInfo.getLatestRestFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
    //            incPowerfailRestCnt();
    //        }
    //    }
    //}

    /**
     * <p>[概 要] 未確認情報（停電）件数カウント処理を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/05 CW22-0126SI対応により追加</p>
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    public void powerfailCount(PowerfailDetailBO powerfailDetailBO) {

        // 警報個別オブジェクト.発生・復旧フラグ＝発生の場合
        if (powerfailDetailBO.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
            // 警報個別オブジェクト.最新発生確認フラグ＝未確認の場合
            if (powerfailDetailBO.getLatestGenFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
                incPowerfailGenCnt();
            }
        // 警報個別オブジェクト.発生・復旧フラグ＝復旧の場合
        } else if (powerfailDetailBO.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            // 警報個別オブジェクト.最新復旧確認フラグ＝未確認の場合
            if (powerfailDetailBO.getLatestRestFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
                incPowerfailRestCnt();
            }
        }
    }

    /**
     * <p>[概 要] 初期ロード時未確認情報（停電）件数カウント処理を行う。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/05 CW22-0308 SI 対応により追加</p>
     * @param powerfailDetailBO ビル停電管理電文・ビル停電管理詳細情報
     */
    public void powerfailCountInitialLoad(PowerfailDetailBO powerfailDetailBO) {

        // 警報個別オブジェクト・最新発生確認フラグ＝未確認の場合
        if (powerfailDetailBO.getLatestGenFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            incPowerfailGenCnt();
        }
        // 警報個別オブジェクト・最新復旧確認フラグ＝未確認の場合
        if (powerfailDetailBO.getLatestRestFlg() == MikakuFlgConstants.NOT_CONFIRMED) {
            incPowerfailRestCnt();
        }
        // 警報個別オブジェクト・初回発生確認フラグ＝未確認でかつ
        // 警報個別オブジェクト・初回発生警報ID != 警報個別オブジェクト・最新発生警報IDの場合
        if ((powerfailDetailBO.getFirstGenFlg() == MikakuFlgConstants.NOT_CONFIRMED)
                && powerfailDetailBO.getFirstGenId() != powerfailDetailBO.getLatestGenId()) {
            incPowerfailGenCnt();
        }
        // 警報個別オブジェクト・初回復旧確認フラグ＝未確認でかつ
        // 警報個別オブジェクト・初回復旧警報ID != 警報個別オブジェクト・最新復旧警報IDの場合
        if ((powerfailDetailBO.getFirstRestFlg() == MikakuFlgConstants.NOT_CONFIRMED)
                && powerfailDetailBO.getFirstRestId() != powerfailDetailBO.getLatestRestId()) {
            incPowerfailRestCnt();
        }
    }
}

/*
 * $Log: UnconfirmedArmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */