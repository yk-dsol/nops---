package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
// CWK2-0228SI4 追加行
import java.util.Map;

import jp.co.ntt_f.ops.client.monitoring.monitoring.common.KeihoSibtJudge;
// CW22-0310SI 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.GenRestDistingConstants;
// CWK2-0141SI4 追加行
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
// CWK2-0228SI4 追加行
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;

/**
 * <p>[概 要] 発生中警報情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/18 CWK2-0329 PT  対応。
 *            2006/04/29 CWK2-0141 SI4 対応。
 *            2006/05/08 CWK2-0228 SI4 対応。
 *            2006/05/23 CWK2-0002 PT2 対応。
 *            2006/09/26 CWK2-0119 MA  対応。
 *            2007/03/12 CW22-0143SI バグ修正。
 *            2007/04/11 CW22-0310SI バグ修正。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大畑 康一
 * @author 2006/04/29 梶村 健太 CWK2-0141 SI4 バグ修正
 * @author 2006/05/08 梶村 健太 CWK2-0228 SI4 バグ修正
 * @author 2006/05/23 梶村 健太 CWK2-0002 PT2 バグ修正
 * @author 2006/09/26 原口 雅則 CWK2-0119 MA  バグ修正
 * @author 2007/03/12 鄭林琳 CW22-0143SI バグ修正
 * @author 2007/04/11 田中 壮一 CW22-0310SI バグ修正
 */
public final class UdgenAlarmInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UdgenAlarmInfo.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * SMJ(M系)件数です。
     */
    private int smjMnCnt = 0;

    /**
     * SMJ(B系)件数です。
     */
    private int smjBCnt = 0;

    /**
     * MJ(M系)件数です。
     */
    private int mjMnCnt = 0;

    /**
     * MJ(B系)件数です。
     */
    private int mjBCnt = 0;

    // CWK2-0141SI4 修正開始
    ///**
    // * MJ(B系)(共有)件数です。
    // */
    //private int mjBComCnt = 0;

    /**
     * MJ(B系)(共有)の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap mjBComMap = new HashMap();
    // CWK2-0141SI4 修正終了

    /**
     * MN(M系)件数です。
     */
    private int mnMnCnt = 0;

    /**
     * MN(B系)件数です。
     */
    private int mnBCnt = 0;

    // CWK2-0141SI4 修正開始
    ///**
    // * MN(B系)(共有)件数です。
    // */
    //private int mnBComCnt = 0;

    /**
     * MN(B系)(共有)の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap mnBComMap = new HashMap();
    // CWK2-0141SI4 修正終了

    /**
     * 通信異常(M系)件数です。
     */
    private int commTrblMnCnt = 0;

    /**
     * 通信異常(B系)件数です。
     */
    private int commTrblBCnt = 0;

    // CWK2-0141SI4 修正開始
    ///**
    // * 通信異常(B系)(共有)件数です。
    // */
    //private int commTrblBComCnt = 0;

    /**
     * 通信異常(B系)(共有)の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap commTrblBComMap = new HashMap();
    // CWK2-0141SI4 修正終了

    // CWK2-0141SI4 修正開始
    ///**
    // * 通信異常(共有)件数です。
    // */
    //private int commTrblComCnt = 0;

    /**
     * 通信異常(共有)の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap commTrblComMap = new HashMap();
    // CWK2-0141SI4 修正終了

    /**
     * 停電(M系)件数です。
     */
    private int powerFailMnCnt = 0;

    /**
     * 停電(B系)件数です。
     */
    private int powerFailBCnt = 0;

    // CWK2-0141SI4 修正開始
    ///**
    // * 停電(共有)件数です。
    // */
    //private int powerFailComCnt = 0;

    /**
     * 停電(共有)の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap powerFailComMap = new HashMap();
    // CWK2-0141SI4 修正終了

    // CWK2-0141SI4 修正開始
    ///**
    // * B系(共有)件数です。
    // */
    //private int bcComCnt = 0;

    /**
     * B系(共有)の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap bcComMap = new HashMap();
    // CWK2-0141SI4 修正終了

    /**
     * ENG(運転)の発生・復旧の状態を監視装置ID、発生警報ID毎に格納するマップです。
     */
    private final HashMap engOpeMap = new HashMap();

    /**
     * ENG(故障)の発生・復旧の状態を監視装置ID、発生警報ID毎に格納するマップです。
     */
    private final HashMap engTrblMap = new HashMap();

    // CWK2-0141SI4 修正開始
    ///**
    // * ENG(運転)(共有)件数です。
    // */
    //private int engOpeComCnt = 0;

    /**
     * ENG(運転)(共有)の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap engOpeComMap = new HashMap();
    // CWK2-0141SI4 修正終了

    // CWK2-0141SI4 修正開始
    ///**
    // * ENG(故障)(共有)件数です。
    // */
    //private int engTrblComCnt = 0;

    /**
     * ENG(故障)(共有)の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap engTrblComMap = new HashMap();
    // CWK2-0141SI4 修正終了

    // CWK2-0228SI4 修正開始
    ///**
    // * 蓄電放電中件数です。
    // */
    //private int accumuDischgCnt = 0;

    /**
     * 蓄電池放電中の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap accumuDischgMap = new HashMap();
    // CWK2-0228SI4 修正終了

    // CWK2-0228SI4 修正開始
    ///**
    // * 蓄電池充電中件数です。
    // */
    //private int accumuChgCnt = 0;

    /**
     * 蓄電池充電中の発生・復旧の状態を発生警報ID毎に格納するマップです。
     */
    private final HashMap accumuChgMap = new HashMap();
    // CWK2-0228SI4 修正終了

    /**
     * 警報発生日時です。
     */
    private Date alarmGenDt;

    /**
     * 停電(M系)発生日時です。
     */
    private Date powerFailMnGenDt;

    /**
     * 停電(M系)発生日時の警報日時識別です。
     */
    private int genKeihoDtSbt = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UdgenAlarmInfo() {
    }

    ///**
    // * <p>[概 要] 蓄電池充電中件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @return 蓄電池充電中件数
    // */
    //public int getAccumuChgCnt() {
    //    return this.accumuChgCnt;
    //}

    ///**
    // * <p>[概 要] 発生中警報情報の蓄電池充電中を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @param newAccumuChgCnt 発生中警報情報の蓄電池充電中
    // */
    //public void setAccumuChgCnt(int newAccumuChgCnt) {
    //    this.accumuChgCnt = newAccumuChgCnt;
    //}

    ///**
    // * <p>[概 要] 蓄電池充電中件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // */
    //public void decAccumuChgCnt() {
    //    this.accumuChgCnt--;
    //}

    ///**
    // * <p>[概 要] 蓄電池充電中件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // */
    //public void incAccumuChgCnt() {
    //    this.accumuChgCnt++;
    //}

    /**
     * <p>[概 要] 蓄電池充電中件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @return 蓄電池充電中件数
     */
    public int getAccumuChgCnt() {
        // 蓄電池充電中マップの反復子取得
        Iterator it = accumuChgMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 蓄電池充電中マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    private void setAccumuChgMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (accumuChgMap.get(new Long(keihoId)) == null
                || ((Integer) accumuChgMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            accumuChgMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    ///**
    // * <p>[概 要] 蓄電放電中件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @return 蓄電放電中件数
    // */
    //public int getAccumuDischgCnt() {
    //    return this.accumuDischgCnt;
    //}

    ///**
    // * <p>[概 要] 蓄電放電中件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @param newAccumuDischgCnt 蓄電放電中件数
    // */
    //public void setAccumuDischgCnt(int newAccumuDischgCnt) {
    //    this.accumuDischgCnt = newAccumuDischgCnt;
    //}

    ///**
    // * <p>[概 要] 蓄電放電中件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // */
    //public void decAccumuDischgCnt() {
    //    this.accumuDischgCnt--;
    //}

    ///**
    // * <p>[概 要] 蓄電放電中件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // */
    //public void incAccumuDischgCnt() {
    //    this.accumuDischgCnt++;
    //}

    /**
     * <p>[概 要] 蓄電放電中件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @return 蓄電放電中件数
     */
    public int getAccumuDischgCnt() {
        // 蓄電放電中マップの反復子取得
        Iterator it = accumuDischgMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 蓄電放電中マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    private void setAccumuDischgMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (accumuDischgMap.get(new Long(keihoId)) == null
                || ((Integer) accumuDischgMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            accumuDischgMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    ///**
    // * <p>[概 要] B系(共有)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @return B系(共有)件数
    // */
    //public int getBcComCnt() {
    //    return this.bcComCnt;
    //}

    ///**
    // * <p>[概 要] B系(共有)件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @param newBcComCnt B系(共有)件数
    // */
    //public void setBcComCnt(int newBcComCnt) {
    //    this.bcComCnt = newBcComCnt;
    //}

    ///**
    // * <p>[概 要] B系(共有)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void decBcComCnt() {
    //    this.bcComCnt--;
    //}

    ///**
    // * <p>[概 要] B系(共有)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void incBcComCnt() {
    //    this.bcComCnt++;
    //}

    /**
     * <p>[概 要] B系(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @return B系(共有)件数
     */
    public int getBcComCnt() {
        // B系(共有)マップの反復子取得
        Iterator it = bcComMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] B系(共有)マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    public void setBcComMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (bcComMap.get(new Long(keihoId)) == null
                || ((Integer) bcComMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            bcComMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    /**
     * <p>[概 要] 通信異常(B系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常(B系)件数
     */
    public int getCommTrblBCnt() {
        return this.commTrblBCnt;
    }

    /**
     * <p>[概 要] 通信異常(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblBCnt 通信異常(B系)件数
     */
    public void setCommTrblBCnt(int newCommTrblBCnt) {
        this.commTrblBCnt = newCommTrblBCnt;
    }

    /**
     * <p>[概 要] 通信異常(B系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decCommTrblBCnt() {
        this.commTrblBCnt--;
    }

    /**
     * <p>[概 要] 通信異常(B系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incCommTrblBCnt() {
        this.commTrblBCnt++;
    }

    ///**
    // * <p>[概 要] 通信異常(共有)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @return 通信異常(共有)件数
    // */
    //public int getCommTrblComCnt() {
    //    return this.commTrblComCnt;
    //}

    ///**
    // * <p>[概 要] 通信異常(共有)件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @param newCommTrblComCnt 通信異常(共有)件数
    // */
    //public void setCommTrblComCnt(int newCommTrblComCnt) {
    //    this.commTrblComCnt = newCommTrblComCnt;
    //}

    ///**
    // * <p>[概 要] 通信異常(共有)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void decCommTrblComCnt() {
    //    this.commTrblComCnt--;
    //}

    ///**
    // * <p>[概 要] 通信異常(共有)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void incCommTrblComCnt() {
    //    this.commTrblComCnt++;
    //}

    /**
     * <p>[概 要] 通信異常(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @return 通信異常(共有)件数
     */
    public int getCommTrblComCnt() {
        // 通信異常(共有)マップの反復子取得
        Iterator it = commTrblComMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 通信異常(共有)マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    public void setCommTrblComMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (commTrblComMap.get(new Long(keihoId)) == null
                || ((Integer) commTrblComMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            commTrblComMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    /**
     * <p>[概 要] 通信異常(M系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信異常(M系)件数
     */
    public int getCommTrblMnCnt() {
        return this.commTrblMnCnt;
    }

    /**
     * <p>[概 要] 通信異常(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommTrblMnCnt 通信異常(M系)件数
     */
    public void setCommTrblMnCnt(int newCommTrblMnCnt) {
        this.commTrblMnCnt = newCommTrblMnCnt;
    }

    /**
     * <p>[概 要] 通信異常(M系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decCommTrblMnCnt() {
        this.commTrblMnCnt--;
    }

    /**
     * <p>[概 要] 通信異常(M系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incCommTrblMnCnt() {
        this.commTrblMnCnt++;
    }

    ///**
    // * <p>[概 要] 通信異常(B系)(共有)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @return 通信異常(B系)(共有)件数
    // */
    //public int getCommTrblBComCnt() {
    //    return this.commTrblBComCnt;
    //}

    ///**
    // * <p>[概 要] 通信異常(B系)(共有)を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @param newCommTrblBComCnt 通信異常(B系)(共有)件数
    // */
    //public void setCommTrblBComCnt(int newCommTrblBComCnt) {
    //    this.commTrblBComCnt = newCommTrblBComCnt;
    //}

    ///**
    // * <p>[概 要] 通信異常(B系)(共有)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void decCommTrblBComCnt() {
    //    this.commTrblBComCnt--;
    //}

    ///**
    // * <p>[概 要] 通信異常(B系)(共有)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void incCommTrblBComCnt() {
    //    this.commTrblBComCnt++;
    //}

    /**
     * <p>[概 要] 通信異常(B系)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @return 通信異常(B系)(共有)件数
     */
    public int getCommTrblBComCnt() {
        // 通信異常(B系)(共有)マップの反復子取得
        Iterator it = commTrblBComMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 通信異常(B系)(共有)マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    public void setCommTrblBComMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (commTrblBComMap.get(new Long(keihoId)) == null
                || ((Integer) commTrblBComMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            commTrblBComMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    ///**
    // * <p>[概 要] ENG(運転)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @return ENG(運転)件数
    // */
    //public int getEngOpeCnt() {
    //    // エンジン(運転)マップの反復子取得
    //    Iterator it = engOpeMap.values().iterator();
    //    // 件数合計変数
    //    int count = 0;
    //    while (it.hasNext()) {
    //        // 1つの監視装置IDのENG(運転)件数を取得
    //        if (((Integer) it.next()).intValue() > 0) {
    //            // ENG(運転)件数が0より大きい場合
    //            // 戻り値の件数合計変数に1加算
    //            count++;
    //        }
    //    }
    //
    //    return count;
    //}

    ///**
    // * <p>[概 要] ENG(運転)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @param sotiId 監視装置ID
    // */
    //public void decEngOpeCnt(String sotiId) {
    //    // エンジン(運転)マップより、監視装置IDのENG(運転)件数を取得
    //    Object obj = engOpeMap.get(sotiId);
    //    if (obj != null) {
    //        // 監視装置IDの件数が存在している場合
    //        // 既存の件数を1減算する
    //        engOpeMap.put(sotiId, new Integer(((Integer) obj).intValue() - 1));
    //    } else {
    //        // 引数の監視装置IDの件数がまだ作成されていない場合
    //        // 監視装置IDで新規にマイナス1で件数情報を作成
    //        engOpeMap.put(sotiId, new Integer(-1));
    //    }
    //}

    ///**
    // * <p>[概 要] ENG(運転)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @param sotiId 監視装置ID
    // */
    //public void incEngOpeCnt(String sotiId) {
    //    // エンジン(運転)マップより、監視装置IDのENG(運転)件数を取得
    //    Object obj = engOpeMap.get(sotiId);
    //    if (obj != null) {
    //        // 監視装置IDの件数が存在している場合
    //        // 既存の件数を1加算する
    //        engOpeMap.put(sotiId, new Integer(((Integer) obj).intValue() + 1));
    //    } else {
    //        // 引数の監視装置IDの件数がまだ作成されていない場合
    //        // 監視装置IDで新規に1で件数情報を作成
    //        engOpeMap.put(sotiId, new Integer(1));
    //    }
    //}

    /**
     * <p>[概 要] ENG(運転)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @return ENG(運転)件数
     */
    public int getEngOpeCnt() {
        // ENG(運転)マップの反復子取得
        Iterator it = engOpeMap.values().iterator();
        // 監視装置ID単位のENG(運転)マップ定義
        HashMap engOpeSotiIdMap = null;
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            Object obj = it.next();
            if (obj == null) {
                continue;
            } else {
                engOpeSotiIdMap = (HashMap)obj;
            }
            // 1つの監視装置IDのENG(運転)件数を取得
            if (getEngOpeSotiIdCnt(engOpeSotiIdMap) > 0) {
                // ENG(運転)件数が0より大きい場合
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 監視装置ID単位のENG(運転)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @param engOpeSotiIdMap 監視装置ID単位のENG(運転)マップ
     * @return 監視装置ID単位のENG(運転)件数
     */
    private int getEngOpeSotiIdCnt(Map engOpeSotiIdMap) {
        // 監視装置ID単位のENG(運転)マップの反復子取得
        Iterator it = engOpeSotiIdMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] ENG(運転)マップに設定します。</p>
     * <p>[詳 細] 監視装置ID、警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @param sotiId 監視装置ID
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    private void setEngOpeMap(String sotiId, long keihoId, int heHuFlg) {

        // 監視装置ID単位のENG(運転)マップ定義
        HashMap engOpeSotiIdMap = null;
        // ENG(運転)マップより、監視装置ID単位のENG(運転)マップを取得
        Object obj = engOpeMap.get(sotiId);
        if (obj == null) {
            engOpeSotiIdMap = new HashMap();
        } else {
            engOpeSotiIdMap = (HashMap)obj;
        }

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (engOpeSotiIdMap.get(new Long(keihoId)) == null
                || ((Integer) engOpeSotiIdMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            engOpeSotiIdMap.put(new Long(keihoId), new Integer(heHuFlg));
        }

        // 監視装置ID単位のENG(運転)マップをENG(運転)マップに設定
        engOpeMap.put(sotiId, engOpeSotiIdMap);
    }

    ///**
    // * <p>[概 要] ENG(運転)(共有)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @return ENG(運転)(共有)件数
    // */
    //public int getEngOpeComCnt() {
    //    return this.engOpeComCnt;
    //}

    ///**
    // * <p>[概 要] ENG(運転)(共有)件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @param newEngOpeComCnt ENG(運転)(共有)件数
    // */
    //public void setEngOpeComCnt(int newEngOpeComCnt) {
    //    this.engOpeComCnt = newEngOpeComCnt;
    //}

    ///**
    // * <p>[概 要] ENG(運転)(共有)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void decEngOpeComCnt() {
    //    this.engOpeComCnt--;
    //}

    ///**
    // * <p>[概 要] ENG(運転)(共有)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void incEngOpeComCnt() {
    //    this.engOpeComCnt++;
    //}

    /**
     * <p>[概 要] ENG(運転)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @return ENG(運転)(共有)件数
     */
    public int getEngOpeComCnt() {
        // ENG(運転)(共有)マップの反復子取得
        Iterator it = engOpeComMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] ENG(運転)(共有)マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    public void setEngOpeComMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (engOpeComMap.get(new Long(keihoId)) == null
                || ((Integer) engOpeComMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            engOpeComMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    ///**
    // * <p>[概 要] ENG(故障)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @return ENG(故障)件数
    // */
    //public int getEngTrblCnt() {
    //    // エンジン(運転)マップの反復子取得
    //    Iterator it = engTrblMap.values().iterator();
    //    // 件数合計変数
    //    int count = 0;
    //    while (it.hasNext()) {
    //        // 1つの監視装置IDのENG(運転)件数を取得
    //        if (((Integer) it.next()).intValue() > 0) {
    //            // ENG(運転)件数が0より大きい場合
    //            // 戻り値の件数合計変数に1加算
    //            count++;
    //        }
    //    }
    //
    //    return count;
    //}

    ///**
    // * <p>[概 要] ENG(故障)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @param sotiId 監視装置ID
    // */
    //public void decEngTrblCnt(String sotiId) {
    //    // エンジン(故障)マップより、監視装置IDのENG(故障)件数を取得
    //    Object obj = engTrblMap.get(sotiId);
    //    if (obj != null) {
    //        // 監視装置IDの件数が存在している場合
    //        // 既存の件数を1減算する
    //        engTrblMap.put(sotiId, new Integer(((Integer) obj).intValue() - 1));
    //    } else {
    //        // 引数の監視装置IDの件数がまだ作成されていない場合
    //        // 監視装置IDで新規にマイナス1で件数情報を作成
    //        engTrblMap.put(sotiId, new Integer(-1));
    //    }
    //}

    ///**
    // * <p>[概 要] ENG(故障)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @param sotiId 監視装置ID
    // */
    //public void incEngTrblCnt(String sotiId) {
    //    // エンジン(故障)マップより、監視装置IDのENG(故障)件数を取得
    //    Object obj = engTrblMap.get(sotiId);
    //    if (obj != null) {
    //        // 監視装置IDの件数が存在している場合
    //        // 既存の件数を1加算する
    //        engTrblMap.put(sotiId, new Integer(((Integer) obj).intValue() + 1));
    //    } else {
    //        // 引数の監視装置IDの件数がまだ作成されていない場合
    //        // 監視装置IDで新規に1で件数情報を作成
    //        engTrblMap.put(sotiId, new Integer(1));
    //    }
    //}

    /**
     * <p>[概 要] ENG(故障)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @return ENG(故障)件数
     */
    public int getEngTrblCnt() {
        // ENG(故障)マップの反復子取得
        Iterator it = engTrblMap.values().iterator();
        // 監視装置ID単位のENG(故障)マップ定義
        HashMap engTrblSotiIdMap = null;
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            Object obj = it.next();
            if (obj == null) {
                continue;
            } else {
                engTrblSotiIdMap = (HashMap)obj;
            }
            // 1つの監視装置IDのENG(故障)件数を取得
            if (getEngTrblSotiIdCnt(engTrblSotiIdMap) > 0) {
                // ENG(故障)件数が0より大きい場合
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 監視装置ID単位のENG(故障)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @param engTrblSotiIdMap 監視装置ID単位のENG(故障)マップ
     * @return 監視装置ID単位のENG(故障)件数
     */
    private int getEngTrblSotiIdCnt(Map engTrblSotiIdMap) {
        // 監視装置ID単位のENG(故障)マップの反復子取得
        Iterator it = engTrblSotiIdMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] ENG(故障)マップに設定します。</p>
     * <p>[詳 細] 監視装置ID、警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @param sotiId 監視装置ID
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    private void setEngTrblMap(String sotiId, long keihoId, int heHuFlg) {

        // 監視装置ID単位のENG(故障)マップ定義
        HashMap engTrblSotiIdMap = null;
        // ENG(故障)マップより、監視装置ID単位のENG(故障)マップを取得
        Object obj = engTrblMap.get(sotiId);
        if (obj == null) {
            engTrblSotiIdMap = new HashMap();
        } else {
            engTrblSotiIdMap = (HashMap)obj;
        }

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (engTrblSotiIdMap.get(new Long(keihoId)) == null
                || ((Integer) engTrblSotiIdMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            engTrblSotiIdMap.put(new Long(keihoId), new Integer(heHuFlg));
        }

        // 監視装置ID単位のENG(故障)マップをENG(故障)マップに設定
        engTrblMap.put(sotiId, engTrblSotiIdMap);
    }

    ///**
    // * <p>[概 要] ENG(故障)(共有)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @return ENG(故障)(共有)件数
    // */
    //public int getEngTrblComCnt() {
    //    return this.engTrblComCnt;
    //}

    ///**
    // * <p>[概 要] ENG(故障)(共有)件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @param newEngTrblComCnt ENG(故障)(共有)件数
    // */
    //public void setEngTrblComCnt(int newEngTrblComCnt) {
    //    this.engTrblComCnt = newEngTrblComCnt;
    //}

    ///**
    // * <p>[概 要] ENG(故障)(共有)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void decEngTrblComCnt() {
    //    this.engTrblComCnt--;
    //}

    ///**
    // * <p>[概 要] ENG(故障)(共有)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void incEngTrblComCnt() {
    //    this.engTrblComCnt++;
    //}

    /**
     * <p>[概 要] ENG(故障)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @return ENG(故障)(共有)件数
     */
    public int getEngTrblComCnt() {
        // ENG(故障)(共有)マップの反復子取得
        Iterator it = engTrblComMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] ENG(故障)(共有)マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    public void setEngTrblComMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (engTrblComMap.get(new Long(keihoId)) == null
                || ((Integer) engTrblComMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            engTrblComMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    /**
     * <p>[概 要] MJ(B系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MJ(B系)件数
     */
    public int getMjBCnt() {
        return this.mjBCnt;
    }

    /**
     * <p>[概 要] MJ(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjBCnt MJ(B系)件数
     */
    public void setMjBCnt(int newMjBCnt) {
        this.mjBCnt = newMjBCnt;
    }

    /**
     * <p>[概 要] MJ(B系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decMjBCnt() {
        this.mjBCnt--;
    }

    /**
     * <p>[概 要] MJ(B系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incMjBCnt() {
        this.mjBCnt++;
    }

    /**
     * <p>[概 要] MJ(M系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MJ(M系)件数
     */
    public int getMjMnCnt() {
        return this.mjMnCnt;
    }

    /**
     * <p>[概 要] MJ(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMjMnCnt MJ(M系)件数
     */
    public void setMjMnCnt(int newMjMnCnt) {
        this.mjMnCnt = newMjMnCnt;
    }

    /**
     * <p>[概 要] MJ(M系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decMjMnCnt() {
        this.mjMnCnt--;
    }

    /**
     * <p>[概 要] MJ(M系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incMjMnCnt() {
        this.mjMnCnt++;
    }

    ///**
    // * <p>[概 要] MJ(B系)(共有)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @return MJ(B系)(共有)件数
    // */
    //public int getMjBComCnt() {
    //    return this.mjBComCnt;
    //}

    ///**
    // * <p>[概 要] MJ(B系)(共有)件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @param newMjBComCnt MJ(B系)(共有)件数
    // */
    //public void setMjBComCnt(int newMjBComCnt) {
    //    this.mjBComCnt = newMjBComCnt;
    //}

    ///**
    // * <p>[概 要] MJ(B系)(共有)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void decMjBComCnt() {
    //    this.mjBComCnt--;
    //}

    ///**
    // * <p>[概 要] MJ(B系)(共有)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void incMjBComCnt() {
    //    this.mjBComCnt++;
    //}

    /**
     * <p>[概 要] MJ(B系)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @return MJ(B系)(共有)件数
     */
    public int getMjBComCnt() {
        // MJ(B系)(共有)マップの反復子取得
        Iterator it = mjBComMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] MJ(B系)(共有)マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    public void setMjBComMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (mjBComMap.get(new Long(keihoId)) == null
                || ((Integer) mjBComMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            mjBComMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    /**
     * <p>[概 要] MN(B系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MN(B系)件数
     */
    public int getMnBCnt() {
        return this.mnBCnt;
    }

    /**
     * <p>[概 要] MN(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnBCnt MN(B系)件数
     */
    public void setMnBCnt(int newMnBCnt) {
        this.mnBCnt = newMnBCnt;
    }

    /**
     * <p>[概 要] MN(B系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decMnBCnt() {
        this.mnBCnt--;
    }

    /**
     * <p>[概 要] MN(B系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incMnBCnt() {
        this.mnBCnt++;
    }

    /**
     * <p>[概 要] MN(M系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return MN(M系)件数
     */
    public int getMnMnCnt() {
        return this.mnMnCnt;
    }

    /**
     * <p>[概 要] MN(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMnMnCnt MN(M系)件数
     */
    public void setMnMnCnt(int newMnMnCnt) {
        this.mnMnCnt = newMnMnCnt;
    }

    /**
     * <p>[概 要] MN(M系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decMnMnCnt() {
        this.mnMnCnt--;
    }

    /**
     * <p>[概 要] MN(M系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incMnMnCnt() {
        this.mnMnCnt++;
    }

    ///**
    // * <p>[概 要] MN(B系)(共有)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @return MN(B系)(共有)件数
    // */
    //public int getMnBComCnt() {
    //    return this.mnBComCnt;
    //}

    ///**
    // * <p>[概 要] MN(B系)(共有)件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @param newMnBComCnt MN(B系)(共有)件数
    // */
    //public void setMnBComCnt(int newMnBComCnt) {
    //    this.mnBComCnt = newMnBComCnt;
    //}

    ///**
    // * <p>[概 要] MN(B系)(共有)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void decMnBComCnt() {
    //    this.mnBComCnt--;
    //}

    ///**
    // * <p>[概 要] MN(B系)(共有)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void incMnBComCnt() {
    //    this.mnBComCnt++;
    //}

    /**
     * <p>[概 要] MN(B系)(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @return MN(B系)(共有)件数
     */
    public int getMnBComCnt() {
        // MN(B系)(共有)マップの反復子取得
        Iterator it = mnBComMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] MN(B系)(共有)マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    public void setMnBComMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (mnBComMap.get(new Long(keihoId)) == null
                || ((Integer) mnBComMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            mnBComMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    /**
     * <p>[概 要] 停電(B系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(B系)件数
     */
    public int getPowerFailBCnt() {
        return this.powerFailBCnt;
    }

    /**
     * <p>[概 要] 停電(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailBCnt 停電(B系)件数
     */
    public void setPowerFailBCnt(int newPowerFailBCnt) {
        this.powerFailBCnt = newPowerFailBCnt;
    }

    /**
     * <p>[概 要] 停電(B系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decPowerFailBCnt() {
        this.powerFailBCnt--;
    }

    /**
     * <p>[概 要] 停電(B系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incPowerFailBCnt() {
        this.powerFailBCnt++;
    }

    ///**
    // * <p>[概 要] 停電(共有)件数を返します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @return 停電(共有)件数
    // */
    //public int getPowerFailComCnt() {
    //    return this.powerFailComCnt;
    //}

    ///**
    // * <p>[概 要] 停電(共有)件数を設定します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // * @param newPowerFailComCnt 停電(共有)件数
    // */
    //public void setPowerFailComCnt(int newPowerFailComCnt) {
    //    this.powerFailComCnt = newPowerFailComCnt;
    //}

    ///**
    // * <p>[概 要] 停電(共有)件数を1減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void decPowerFailComCnt() {
    //    powerFailComCnt--;
    //}

    ///**
    // * <p>[概 要] 停電(共有)件数を1加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0141 SI4 バグ修正により削除
    // */
    //public void incPowerFailComCnt() {
    //    this.powerFailComCnt++;
    //}

    /**
     * <p>[概 要] 停電(共有)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @return 停電(共有)件数
     */
    public int getPowerFailComCnt() {
        // 停電(共有)マップの反復子取得
        Iterator it = powerFailComMap.values().iterator();
        // 件数合計変数
        int count = 0;
        while (it.hasNext()) {
            // 発生復旧フラグが「発生」の場合
            if (((Integer) it.next()).intValue() == HeHuFlgConstants.GENERATING) {
                // 戻り値の件数合計変数に1加算
                count++;
            }
        }
        return count;
    }

    /**
     * <p>[概 要] 停電(共有)マップに設定します。</p>
     * <p>[詳 細] 警報ID単位の発生・復旧状態を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0141 SI4 バグ修正により追加
     * @param keihoId 警報ID
     * @param heHuFlg 発生復旧フラグ
     */
    public void setPowerFailComMap(long keihoId, int heHuFlg) {

        // 警報IDに関連する情報が存在しない、又は既存警報が発生の場合
        if (powerFailComMap.get(new Long(keihoId)) == null
                || ((Integer) powerFailComMap.get(new Long(keihoId))).intValue() == HeHuFlgConstants.GENERATING) {
            powerFailComMap.put(new Long(keihoId), new Integer(heHuFlg));
        }
    }

    /**
     * <p>[概 要] 停電(M系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(M系)件数
     */
    public int getPowerFailMnCnt() {
        return this.powerFailMnCnt;
    }

    /**
     * <p>[概 要] 停電(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailMnCnt 停電(M系)件数
     */
    public void setPowerFailMnCnt(int newPowerFailMnCnt) {
        this.powerFailMnCnt = newPowerFailMnCnt;
    }

    /**
     * <p>[概 要] 停電(M系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decPowerFailMnCnt() {
        this.powerFailMnCnt--;
    }

    /**
     * <p>[概 要] 停電(M系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incPowerFailMnCnt() {
        this.powerFailMnCnt++;
    }

    /**
     * <p>[概 要] SMJ(B系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SMJ(B系)件数
     */
    public int getSmjBCnt() {
        return this.smjBCnt;
    }

    /**
     * <p>[概 要] SMJ(B系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjBCnt SMJ(B系)件数
     */
    public void setSmjBCnt(int newSmjBCnt) {
        this.smjBCnt = newSmjBCnt;
    }

    /**
     * <p>[概 要] SMJ(B系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decSmjBCnt() {
        this.smjBCnt--;
    }

    /**
     * <p>[概 要] SMJ(B系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSmjBCnt() {
        this.smjBCnt++;
    }

    /**
     * <p>[概 要] SMJ(M系)件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SMJ(M系)件数
     */
    public int getSmjMnCnt() {
        return this.smjMnCnt;
    }

    /**
     * <p>[概 要] SMJ(M系)件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSmjMnCnt SMJ(M系)件数
     */
    public void setSmjMnCnt(int newSmjMnCnt) {
        this.smjMnCnt = newSmjMnCnt;
    }

    /**
     * <p>[概 要] SMJ(M系)件数を1減算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void decSmjMnCnt() {
        this.smjMnCnt--;
    }

    /**
     * <p>[概 要] SMJ(M系)件数を1加算します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void incSmjMnCnt() {
        this.smjMnCnt++;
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
     * <p>[概 要] 停電(M系)発生日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(M系)発生日時
     */
    public Date getPowerFailMnGenDt() {
        return this.powerFailMnGenDt;
    }

    /**
     * <p>[概 要] 停電(M系)発生日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPowerFailMnGenDt 停電(M系)発生日時
     */
    public void setPowerFailMnGenDt(Date newPowerFailMnGenDt) {
        this.powerFailMnGenDt = newPowerFailMnGenDt;
    }

    /**
     * <p>[概 要] 停電(M系)発生日時の警報日時識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 停電(M系)発生日時の警報日時識別
     */
    public int getGenKeihoDtSbt() {
        return this.genKeihoDtSbt;
    }

    /**
     * <p>[概 要] 停電(M系)発生日時の警報日時識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGenKeihoDtSbt 停電(M系)発生日時の警報日時識別
     */
    public void setGenKeihoDtSbt(int newGenKeihoDtSbt) {
        this.genKeihoDtSbt = newGenKeihoDtSbt;
    }

    /**
     * <p>[概 要] 発生中警報情報の各項目を加算します。</p>
     * <p>[詳 細] 警報情報の発生中画面表示フラグを"表示する"に設定した時に呼び出されます。
     *            この処理で警報種別を判断し、該当項目の件数を加算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mbFlg M系･簡易RE識別フラグ
     * @param keihousbtCd 警報種別CD
     */
    public void incrementThis(int mbFlg, int keihousbtCd) {

        // M系･簡易RE識別フラグ判定
        switch (mbFlg) {
            case MbFlgConstants.M:
                // M系の場合

                // 警報種別CD判定
                if (KeihoSibtJudge.isSMJ(keihousbtCd)) {
                    // SMJの場合、SMJ(M系)加算
                    incSmjMnCnt();
                } else if (KeihoSibtJudge.isMJ(keihousbtCd)) {
                    // MJの場合、MJ(M系)加算
                    incMjMnCnt();
                } else if (KeihoSibtJudge.isMN(keihousbtCd)) {
                    // MNの場合、MN(M系)加算
                    incMnMnCnt();
                } else if (KeihoSibtJudge.isCommTrouble(keihousbtCd)) {
                    // 通信異常の場合、通信異常(M系)加算
                    incCommTrblMnCnt();
                } else if (KeihoSibtJudge.isPowerFailure(keihousbtCd)) {
                    // 停電の場合、停電(M系)加算
                    incPowerFailMnCnt();
                }

                break;

            case MbFlgConstants.BKUPRE:
                // B系の場合

                // 警報種別CD判定
                if (KeihoSibtJudge.isSMJ(keihousbtCd)) {
                    // SMJの場合、SMJ(B系)加算
                    incSmjBCnt();
                } else if (KeihoSibtJudge.isMJ(keihousbtCd)) {
                    // MJの場合、MJ(B系)加算
                    incMjBCnt();
                } else if (KeihoSibtJudge.isMN(keihousbtCd)) {
                    // MNの場合、MN(B系)加算
                    incMnBCnt();
                } else if (KeihoSibtJudge.isCommTrouble(keihousbtCd)) {
                    // 通信異常の場合、通信異常(B系)加算
                    incCommTrblBCnt();
                } else if (KeihoSibtJudge.isPowerFailure(keihousbtCd)) {
                    // 停電の場合、停電(B系)加算
                    incPowerFailBCnt();
                }

                break;

            default:
                // M系でもB系でもない場合は直ちに終了
                return;
        }

    }

    ///**
    // * <p>[概 要] 地気端子種別の各項目を加算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @param tikitansisbtCd 地気端子種別CD判定処理
    // * @param sotiId 監視装置ID
    // */
    //public void incrementTikitansi(int tikitansisbtCd, String sotiId) {
    //
    //    // 地気端子種別CD判定処理
    //    switch (tikitansisbtCd) {
    //        case TikiTansiSbtCdConstants.ENGINE_OPERATION:
    //            // エンジン運転の場合、ENG(運転)加算
    //            incEngOpeCnt(sotiId);
    //            break;
    //        case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
    //            // エンジン故障の場合、ENG(故障)加算
    //            incEngTrblCnt(sotiId);
    //            break;
    //        case TikiTansiSbtCdConstants.BATTERY_DISCHARGE:
    //            // 蓄電池放電中の場合、蓄電池放電中加算
    //            incAccumuDischgCnt();
    //            break;
    //        case TikiTansiSbtCdConstants.BATTERY_CHARGE:
    //            // 蓄電池充電中、蓄電池充電中加算
    //            incAccumuChgCnt();
    //            break;
    //        default:
    //            // 条件に該当しない場合は直ちに終了
    //            return;
    //    }
    //
    //}

    /**
     * <p>[概 要] 発生中警報情報の各項目を減算します。</p>
     * <p>[詳 細] 警報情報の発生中画面表示フラグを"表示しない"に設定した時に呼び出されます。
     *            この処理で警報種別を判断し、該当項目の件数を減算します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mbFlg M系･簡易RE識別フラグ
     * @param keihousbtCd 警報種別CD
     */
    public void decrementThis(int mbFlg, int keihousbtCd) {

        // M系･簡易RE識別フラグ判定
        switch (mbFlg) {
            case MbFlgConstants.M:
                // M系の場合

                // 警報種別CD判定
                if (KeihoSibtJudge.isSMJ(keihousbtCd)) {
                    // SMJの場合、SMJ(M系)減算
                    decSmjMnCnt();
                } else if (KeihoSibtJudge.isMJ(keihousbtCd)) {
                    // MJの場合、MJ(M系)減算
                    decMjMnCnt();
                } else if (KeihoSibtJudge.isMN(keihousbtCd)) {
                    // MNの場合、MN(M系)減算
                    decMnMnCnt();
                } else if (KeihoSibtJudge.isCommTrouble(keihousbtCd)) {
                    // 通信異常の場合、通信異常(M系)減算
                    decCommTrblMnCnt();
                } else if (KeihoSibtJudge.isPowerFailure(keihousbtCd)) {
                    // 停電の場合、停電(M系)減算
                    decPowerFailMnCnt();
                    if (getPowerFailMnCnt() == 0) {
                        // 停電(M系)が0件になったら、停電(M系)発生日時クリアー
                        setPowerFailMnGenDt(null);
                    }
                }

                break;

            case MbFlgConstants.BKUPRE:
                // B系の場合

                // 警報種別CD判定
                if (KeihoSibtJudge.isSMJ(keihousbtCd)) {
                    // SMJの場合、SMJ(B系)減算
                    decSmjBCnt();
                } else if (KeihoSibtJudge.isMJ(keihousbtCd)) {
                    // MJの場合、MJ(B系)減算
                    decMjBCnt();
                } else if (KeihoSibtJudge.isMN(keihousbtCd)) {
                    // MNの場合、MN(B系)減算
                    decMnBCnt();
                } else if (KeihoSibtJudge.isCommTrouble(keihousbtCd)) {
                    // 通信異常の場合、通信異常(B系)減算
                    decCommTrblBCnt();
                } else if (KeihoSibtJudge.isPowerFailure(keihousbtCd)) {
                    // 停電の場合、停電(B系)減算
                    decPowerFailBCnt();
                }

                break;

            default:
                // M系でもB系でもない場合は直ちに終了
                return;
        }

        if (!isExistsThis()) {
            // 自分自身の警報が存在していなければ、警報発生日時クリアー
            setAlarmGenDt(null);
        }

    }

    ///**
    // * <p>[概 要] 地気端子種別の各項目を減算します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <P>[履 歴] CWK2-0228 SI4 バグ修正により削除
    // * @param tikitansisbtCd 地気端子種別CD判定処理
    // * @param sotiId 監視装置ID
    // */
    //public void decrementTikitansi(int tikitansisbtCd, String sotiId) {
    //
    //    // 地気端子種別CD判定処理
    //    switch (tikitansisbtCd) {
    //        case TikiTansiSbtCdConstants.ENGINE_OPERATION:
    //            // エンジン運転の場合、ENG(運転)減算
    //            decEngOpeCnt(sotiId);
    //            break;
    //        case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
    //            // エンジン故障の場合、ENG(故障)減算
    //            decEngTrblCnt(sotiId);
    //            break;
    //        case TikiTansiSbtCdConstants.BATTERY_DISCHARGE:
    //            // 蓄電池放電中の場合、蓄電池放電中減算
    //            decAccumuDischgCnt();
    //            break;
    //        case TikiTansiSbtCdConstants.BATTERY_CHARGE:
    //            // 蓄電池充電中、蓄電池充電中減算
    //            decAccumuChgCnt();
    //            break;
    //        default:
    //            // 条件に該当しない場合は直ちに終了
    //            return;
    //    }
    //
    //    if (!isExistsThis()) {
    //        // 自分自身の警報が存在していなければ、警報発生日時クリアー
    //        setAlarmGenDt(null);
    //    }
    //
    //}

    /**
     * <p>[概 要] 地気端子種別の各項目に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0228 SI4 バグ修正により追加
     * @param alarmDetailBO 警報個別オブジェクト
     */
    public void setTikitansi(AlarmDetailBO alarmDetailBO) {

        // 地気端子種別CD判定処理
        switch (alarmDetailBO.getTikitansisbtCd()) {
            case TikiTansiSbtCdConstants.ENGINE_OPERATION:
                // エンジン運転の場合、ENG(運転)マップ設定
                setEngOpeMap(alarmDetailBO.getSotiId(), alarmDetailBO.getGenId(), alarmDetailBO.getHeHuFlg());
                break;
            case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
                // エンジン故障の場合、ENG(故障)マップ設定
                setEngTrblMap(alarmDetailBO.getSotiId(), alarmDetailBO.getGenId(), alarmDetailBO.getHeHuFlg());
                break;
            case TikiTansiSbtCdConstants.BATTERY_DISCHARGE:
                // 蓄電池放電中の場合、蓄電池放電中マップ設定
                setAccumuDischgMap(alarmDetailBO.getGenId(), alarmDetailBO.getHeHuFlg());
                break;
            case TikiTansiSbtCdConstants.BATTERY_CHARGE:
                // 蓄電池充電中、蓄電池充電中マップ設定
                setAccumuChgMap(alarmDetailBO.getGenId(), alarmDetailBO.getHeHuFlg());
                break;
            default:
                // 条件に該当しない場合は直ちに終了
                return;
        }

        if (!isExistsThis()) {
            // 自分自身の警報が存在していなければ、警報発生日時クリアー
            setAlarmGenDt(null);
        }

    }
    
    /**
     * <p>[概 要] 地気端子種別の各項目に設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CW22-0143SI バグ修正により追加
     * @param alarmInfo 警報情報オブジェクト
     */
    public void setTikitansi(AlarmInfo alarmInfo) {

        // 地気端子種別CD判定処理
        switch (alarmInfo.getTikitansisbtCd()) {
            case TikiTansiSbtCdConstants.ENGINE_OPERATION:
                // エンジン運転の場合、ENG(運転)マップ設定
                //CW22-0310SI 修正開始
                //setEngOpeMap(alarmInfo.getSotiId(), alarmInfo.getGenId(), alarmInfo.getGenRestDisting());
                setEngOpeMap(alarmInfo.getSotiId(), alarmInfo.getGenId(), GenRestDistingConstants.RESTORATION);
                //CW22-0310SI 修正終了
                break;
            case TikiTansiSbtCdConstants.ENGINE_TROUBLE:
                // エンジン故障の場合、ENG(故障)マップ設定
                //CW22-0310SI 修正開始
                //setEngTrblMap(alarmInfo.getSotiId(), alarmInfo.getGenId(), alarmInfo.getGenRestDisting());
                setEngTrblMap(alarmInfo.getSotiId(), alarmInfo.getGenId(), GenRestDistingConstants.RESTORATION);
                //CW22-0310SI 修正終了
                break;
            case TikiTansiSbtCdConstants.BATTERY_DISCHARGE:
                // 蓄電池放電中の場合、蓄電池放電中マップ設定
                //CW22-0310SI 修正開始
                //setAccumuDischgMap(alarmInfo.getGenId(), alarmInfo.getGenRestDisting());
                setAccumuDischgMap(alarmInfo.getGenId(), GenRestDistingConstants.RESTORATION);
                //CW22-0310SI 修正終了
                break;
            case TikiTansiSbtCdConstants.BATTERY_CHARGE:
                // 蓄電池充電中、蓄電池充電中マップ設定
                //CW22-0310SI 修正開始
                //setAccumuChgMap(alarmInfo.getGenId(), alarmInfo.getGenRestDisting());
                setAccumuChgMap(alarmInfo.getGenId(), GenRestDistingConstants.RESTORATION);
                //CW22-0310SI 修正終了
                break;
            default:
                // 条件に該当しない場合は直ちに終了
                return;
        }

        if (!isExistsThis()) {
            // 自分自身の警報が存在していなければ、警報発生日時クリアー
            setAlarmGenDt(null);
        }

    }

    /**
     * <p>[概 要] 共有警報の各項目をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearComCnt() {

        // CWK2-0141SI4 修正開始
        //// 通信異常(共有)件数クリア
        //setCommTrblComCnt(0);
        //// 停電(共有)件数クリア
        //setPowerFailComCnt(0);
        //// MJ(B系)(共有)件数クリア
        //setMjBComCnt(0);
        //// MN(B系)(共有)件数クリア
        //setMnBComCnt(0);
        //// 通信異常(B系)(共有)件数クリア
        //setCommTrblBComCnt(0);
        //// B系(共有)件数クリア
        //setBcComCnt(0);
        //// ENG(運転)(共有)件数クリア
        //setEngOpeComCnt(0);
        //// ENG(故障)(共有)件数クリア
        //setEngTrblComCnt(0);

        // 通信異常(共有)クリア
        commTrblComMap.clear();
        // 停電(共有)クリア
        powerFailComMap.clear();
        // MJ(B系)(共有)クリア
        mjBComMap.clear();
        // MN(B系)(共有)クリア
        mnBComMap.clear();
        // 通信異常(B系)(共有)クリア
        commTrblBComMap.clear();
        // B系(共有)クリア
        bcComMap.clear();
        // ENG(運転)(共有)クリア
        engOpeComMap.clear();
        // ENG(故障)(共有)クリア
        engTrblComMap.clear();
        // CWK2-0141SI4 修正終了
    }

    /**
     * <p>[概 要] 地気端子種別の各項目をクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearTikitansi() {

        // エンジン運転クリア
        engOpeMap.clear();
        // エンジン故障クリア
        engTrblMap.clear();

        // CWK2-0002PT2 修正開始
        // CWK2-0228SI4 修正開始
        // 蓄電池放電中クリア
        //setAccumuDischgCnt(0);
        //getAccumuDischgCnt();
        accumuDischgMap.clear();
        // 蓄電池充電中クリア
        //setAccumuChgCnt(0);
        //getAccumuChgCnt();
        accumuChgMap.clear();
        // CWK2-0228SI4 修正終了
        // CWK2-0002PT2 修正開始

        if (!isExistsThis()) {
            // 自分自身の警報が存在していなければ、警報発生日時クリアー
            setAlarmGenDt(null);
        }
    }

    /**
     * <p>[概 要] 警報が存在しているかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報が存在している場合true
     */
    public boolean isExists() {

        // CWK2-0141SI4 修正開始
        //return commTrblComCnt > 0
        //        || powerFailComCnt > 0
        //        || mjBComCnt > 0
        //        || mnBComCnt > 0
        //        || commTrblBComCnt > 0
        //        || bcComCnt > 0
        //        || engOpeComCnt > 0
        //        || engTrblComCnt > 0
        //        || isExistsThis();

        return getCommTrblComCnt() > 0
                || getPowerFailComCnt() > 0
                || getMjBComCnt() > 0
                || getMnBComCnt() > 0
                || getCommTrblBComCnt() > 0
                || getBcComCnt() > 0
                || getEngOpeComCnt() > 0
                || getEngTrblComCnt() > 0
                || isExistsThis();
        // CWK2-0141SI4 修正終了
    }

    /**
     * <p>[概 要] 共有警報以外の警報が存在しているかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報が存在している場合true
     */
    private boolean isExistsThis() {

        // CWK2-0228SI4 修正開始
        //return smjMnCnt > 0
        //        || smjBCnt > 0
        //        || mjMnCnt > 0
        //        || mjBCnt > 0
        //        || mnMnCnt > 0
        //        || mnBCnt > 0
        //        || commTrblMnCnt > 0
        //        || commTrblBCnt > 0
        //        || powerFailMnCnt > 0
        //        || powerFailBCnt > 0
        //        || getEngOpeCnt() > 0
        //        || getEngTrblCnt() > 0
        //        || accumuDischgCnt > 0
        //        || accumuChgCnt > 0;

        return smjMnCnt > 0
            || smjBCnt > 0
            || mjMnCnt > 0
            || mjBCnt > 0
            || mnMnCnt > 0
            || mnBCnt > 0
            || commTrblMnCnt > 0
            || commTrblBCnt > 0
            || powerFailMnCnt > 0
            || powerFailBCnt > 0
            || getEngOpeCnt() > 0
            || getEngTrblCnt() > 0
            || getAccumuDischgCnt() > 0
            || getAccumuChgCnt() > 0;
        // CWK2-0228SI4 修正終了
    }

    /**
     * <p>[概 要] 警報が存在しているかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <P>[履 歴] CWK2-0119 MA 対応により追加
     * @return 警報が存在している場合 true
     */
    public boolean isExistsAlarm() {

        return getSmjMnCnt() > 0
                || getSmjBCnt() > 0
                || getMjMnCnt() > 0
                || getMjBCnt() > 0
                || getMnMnCnt() > 0
                || getMnBCnt() > 0
                || getCommTrblMnCnt() > 0
                || getCommTrblBCnt() > 0
                || getPowerFailMnCnt() > 0
                || getPowerFailBCnt() > 0
                || getCommTrblComCnt() > 0
                || getPowerFailComCnt() > 0
                || getMjBComCnt() > 0
                || getMnBComCnt() > 0
                || getCommTrblBComCnt() > 0
                || getBcComCnt() > 0;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        // SMJ(M系)件数
        sb.append("smjMnCnt = ");
        sb.append(smjMnCnt);
        // SMJ(B系)件数
        sb.append(", smjBCnt = ");
        sb.append(smjBCnt);
        // MJ(M系)件数
        sb.append(", mjMnCnt = ");
        sb.append(mjMnCnt);
        // MJ(B系)件数
        sb.append(", mjBCnt = ");
        sb.append(mjBCnt);
        // MJ(B系)(共有)件数
        // CWK2-0141SI4 修正開始
        //sb.append(", mjBComCnt = ");
        //sb.append(mjBComCnt);
        sb.append(", mjBComMap = ");
        sb.append(mjBComMap);
        sb.append(", mjBComCnt = ");
        sb.append(getMjBComCnt());
        // CWK2-0141SI4 修正終了

        // MN(M系)件数
        sb.append(", mnMnCnt = ");
        sb.append(mnMnCnt);
        // MN(B系)件数
        sb.append(", mnBCnt = ");
        sb.append(mnBCnt);
        // MN(B系)(共有)件数
        // CWK2-0141SI4 修正開始
        //sb.append(", mnBComCnt = ");
        //sb.append(mnBComCnt);
        sb.append(", mnBComMap = ");
        sb.append(mnBComMap);
        sb.append(", mnBComCnt = ");
        sb.append(getMnBComCnt());
        // CWK2-0141SI4 修正終了

        // 通信異常(M系)件数
        sb.append(", commTrblMnCnt = ");
        sb.append(commTrblMnCnt);
        // 通信異常(B系)件数
        sb.append(", commTrblBCnt = ");
        sb.append(commTrblBCnt);
        // 通信異常(B系)(共有)件数
        // CWK2-0141SI4 修正開始
        //sb.append(", commTrblBComCnt = ");
        //sb.append(commTrblBComCnt);
        sb.append(", commTrblBComMap = ");
        sb.append(commTrblBComMap);
        sb.append(", commTrblBComCnt = ");
        sb.append(getCommTrblBComCnt());
        // CWK2-0141SI4 修正終了

        // 通信異常(共有)件数
        // CWK2-0141SI4 修正開始
        //sb.append(", commTrblComCnt = ");
        //sb.append(commTrblComCnt);
        sb.append(", commTrblComMap = ");
        sb.append(commTrblComMap);
        sb.append(", commTrblComCnt = ");
        sb.append(getCommTrblComCnt());
        // CWK2-0141SI4 修正終了

        // 停電(M系)件数
        sb.append(", powerFailMnCnt = ");
        sb.append(powerFailMnCnt);
        // 停電(B系)件数
        sb.append(", powerFailBCnt = ");
        sb.append(powerFailBCnt);
        // 停電(共有)件数
        // CWK2-0141SI4 修正開始
        //sb.append(", powerFailComCnt = ");
        //sb.append(powerFailComCnt);
        sb.append(", powerFailComMap = ");
        sb.append(powerFailComMap);
        sb.append(", powerFailComCnt = ");
        sb.append(getPowerFailComCnt());
        // CWK2-0141SI4 修正終了

        // B系(共有)件数
        // CWK2-0141SI4 修正開始
        //sb.append(", bCcomCnt = ");
        //sb.append(bcComCnt);
        sb.append(", bcComMap = ");
        sb.append(bcComMap);
        sb.append(", bCcomCnt = ");
        sb.append(getBcComCnt());
        // CWK2-0141SI4 修正終了

        // ENG(運転)件数
        sb.append(", engOpeMap = ");
        sb.append(engOpeMap);
        sb.append(", getEngOpeCnt = ");
        sb.append(getEngOpeCnt());
        // ENG(故障)件数
        sb.append(", engTrblMap = ");
        sb.append(engTrblMap);
        sb.append(", getEngTrblCnt = ");
        sb.append(getEngTrblCnt());
        // ENG(運転)(共有)件数
        // CWK2-0141SI4 修正開始
        //sb.append(", engOpeComCnt = ");
        //sb.append(engOpeComCnt);
        sb.append(", engOpeComMap = ");
        sb.append(engOpeComMap);
        sb.append(", engOpeComCnt = ");
        sb.append(getEngOpeComCnt());
        // CWK2-0141SI4 修正終了

        // ENG(故障)(共有)件数
        // CWK2-0141SI4 修正開始
        //sb.append(", engTrblComCnt = ");
        //sb.append(engTrblComCnt);
        sb.append(", engTrblComMap = ");
        sb.append(engTrblComMap);
        sb.append(", engTrblComCnt = ");
        sb.append(getEngTrblComCnt());
        // CWK2-0141SI4 修正終了

        // 蓄電放電中件数
        // CWK2-0228SI4 修正開始
        //sb.append(", accumuDischgCnt = ");
        //sb.append(accumuDischgCnt);
        sb.append(", accumuDischgMap = ");
        sb.append(accumuDischgMap);
        sb.append(", accumuDischgCnt = ");
        sb.append(getAccumuDischgCnt());
        // CWK2-0228SI4 修正終了

        // 蓄電池充電中件数
        // CWK2-0228SI4 修正開始
        //sb.append(", accumuChgCnt = ");
        //sb.append(accumuChgCnt);
        sb.append(", accumuChgMap = ");
        sb.append(accumuChgMap);
        sb.append(", accumuChgCnt = ");
        sb.append(getAccumuChgCnt());
        // CWK2-0228SI4 修正終了

        // 停電(M系)発生日時の警報日時識別
        sb.append(", genKeihoDtSbt = ");
        sb.append(genKeihoDtSbt);
        // 停電(M系)発生日時
        sb.append(", powerFailMnGenDt = ");
        sb.append(powerFailMnGenDt);
        // 警報発生日時
        sb.append(", alarmGenDt = ");
        sb.append(alarmGenDt);

        return sb.toString();
    }
}

/*
 * $Log: UdgenAlarmInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */