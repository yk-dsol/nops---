package jp.co.ntt_f.ops.publishing.common.services.station;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBO;
//CWK2-0136SI3 修正開始
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBillBO;
//CWK2-0136SI3 修正終了

/**
 * <p>[概 要] 初期ロード端末情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136SI3 対応。
 *            2006/4/11 CWK2-0054SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2006/4/11 戸谷 孝太郎 CWK2-0054SI4 バグ修正
 */
public final class InitialLoadingTermInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingTermInfo.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 端末管理ＩＤです。
     */
    private String termId;

    /**
     * 初期ロード中フラグです。
     */
    private boolean duringLoadFlag;

    /**
     * 初期ロード要求キューです。
     */
    private LinkedList reqLoadList = new LinkedList();

    /**
     * 予備端末切替情報リストです。
     */
    private List spareInfoList = new ArrayList();

    /**
     * データ反映ビルリストです。
     */
    private List dataRefBuildList = new ArrayList();

    //CWK2-0136SI3 修正開始
    /**
     * 引継ぎ用初期ロードビル情報オブジェクトです。
     */
    private InitialLoadingBillBO storedBillBO = new InitialLoadingBillBO();

    /**
     * 再接続フラグです。
     */
    private boolean reconnectFlg;
    //CWK2-0136SI3 修正終了

    //CWK2-0054SI4 修正開始
    /**
     * 切り戻し・引き取り中接続フラグです。
     */
    private boolean returnReceiptConnectFlg = false;
    //CWK2-0054SI4 修正終了

    /**
     * <p>[概 要] 端末管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ＩＤ
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ＩＤ
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] 初期ロード中フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード中フラグ
     */
    public boolean getDuringLoadFlag() {
        return duringLoadFlag;
    }

    /**
     * <p>[概 要] 初期ロード中フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDuringLoadFlag 初期ロード中フラグ
     */
    public void setDuringLoadFlag(boolean newDuringLoadFlag) {
        duringLoadFlag = newDuringLoadFlag;
    }

    /**
     * <p>[概 要] 初期ロード要求キューに要求を追加します。</p>
     * <p>[詳 細] 初期ロード実行中でなく、待機中要求が最優先処理後の初期ロードの場合、待機要求を削除します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newLoadBO 初期ロード要求オブジェクト
     */
    public void addReqLoad(InitialLoadingBO newLoadBO) {
        //CWK2-0136SI3 修正開始
        int reqnum = reqLoadList.size();
        //初期ロード実行中でなく、待機中要求が最優先処理後の初期ロードの場合、待機要求を削除
        if (reqnum == 1 && getFirstReqLoad().isRestLoadRank() && !duringLoadFlag) {
            removeFirstReqLoad();
        }
        //CWK2-0136SI3 修正終了
        reqLoadList.addLast(newLoadBO);
    }

    /**
     * <p>[概 要] 初期ロード要求キューの先頭の要求を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void removeFirstReqLoad() {
        reqLoadList.removeFirst();
    }

    /**
     * <p>[概 要] 初期ロード要求キューのサイズを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード要求キューのサイズ
     */
    public int getReqLoadListSize() {
        return reqLoadList.size();
    }

    /**
     * <p>[概 要] 初期ロード要求キュー内の先頭の初期ロード要求オブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード要求オブジェクト
     */
    public InitialLoadingBO getFirstReqLoad() {
        return (InitialLoadingBO)reqLoadList.getFirst();
    }

    /**
     * <p>[概 要] 予備端末切替情報リストに予備端末切替情報を追加します。</p>
     * <p>[詳 細] 重複する場合はリストへの追加は行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpareInfo 予備端末切替情報
     */
    public void addSpareInfo(InitialLoadingBO newSpareInfo) {
        if (!spareInfoList.contains(newSpareInfo)) {
            spareInfoList.add(newSpareInfo);
        }
    }

    /**
     * <p>[概 要] 予備端末切替情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 予備端末切替情報リスト
     */
    public List getSpareInfo() {
        return spareInfoList;
    }

    /**
     * <p>[概 要] 予備端末切替情報リストをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearSpareInfo() {
        spareInfoList.clear();
    }

    /**
     * <p>[概 要] データ反映ビルリストにデータ反映ビル情報を追加します。</p>
     * <p>[詳 細] 重複する場合はリストへの追加は行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataRefBuildList データ反映ビル情報
     */
    public void addDataRefBuildList(List newDataRefBuildList) {
        dataRefBuildList.addAll(newDataRefBuildList);
    }

    /**
     * <p>[概 要] データ反映ビルリストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ反映ビルリスト
     */
    public List getDataRefBuildList() {
        return dataRefBuildList;
    }

    /**
     * <p>[概 要] データ反映ビルリストをクリアします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void clearDataRefBuildList() {
        dataRefBuildList.clear();
    }

    //CWK2-0136SI3 修正開始
    /**
     * <p>[概 要] 引継ぎ用初期ロードビル情報オブジェクトを設定します。</p>
     * <p>[詳 細] 次回の初期ロードに引き継ぐためのビル情報オブジェクトを設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newStoredBillBO 引継ぎ用初期ロードビルオブジェクト
     */
    public void setStoredBillBO(InitialLoadingBillBO newStoredBillBO) {
        storedBillBO = newStoredBillBO;
    }

    /**
     * <p>[概 要] 引継ぎ用初期ロードビルオブジェクトを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 引継ぎ用初期ロードビルオブジェクト
     */
    public InitialLoadingBillBO getStoredBillBO() {
        return storedBillBO;
    }

    /**
     * <p>[概 要] 再接続フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再接続フラグ
     */
    public boolean getReconnectFlg() {
        return reconnectFlg;
    }

    /**
     * <p>[概 要] 再接続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReconnectFlg 再接続フラグ
     */
    public void setReconnectFlg(boolean newReconnectFlg) {
        reconnectFlg = newReconnectFlg;
    }
    //CWK2-0136SI3 修正終了

    //CWK2-0054SI4 修正開始
    /**
     * <p>[概 要] 切り戻し・引き取り中接続フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 切り戻し・引き取り中接続フラグ
     */
    public boolean getReturnReceiptConnectFlg() {
        return returnReceiptConnectFlg;
    }

    /**
     * <p>[概 要] 切り戻し・引き取り中接続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReturnReceiptConnectFlg 切り戻し・引き取り中接続フラグ
     */
    public void setReturnReceiptConnectFlg(boolean newReturnReceiptConnectFlg) {
        returnReceiptConnectFlg = newReturnReceiptConnectFlg;
    }
    //CWK2-0054SI4 修正終了

    /**
     * <p>[概 要] 新たに初期ロード要求を追加できる状態かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 既存の要求が１つもない、もしくは既存の要求が１つで初期ロード中、
     *            もしくは待機中ロードが最優先の後の初期ロードのいずれかの場合、新たな要求を追加可能とします。</p>
     * @return 要求を追加可能な場合はtrue、そうでない場合はfalse
     */
    public boolean isPossibleAddRequest() {
        int reqnum = reqLoadList.size();
        //CWK2-0136SI3 修正開始
        //return (reqnum == 0 || (duringLoadFlag && reqnum == 1));
        if (reqnum == 0 || (duringLoadFlag && reqnum == 1)
                || (reqnum == 1 && getFirstReqLoad().isLoadRankEstimated() && getFirstReqLoad().isRestLoadRank())) {
            return true;
        }
        return false;
        //CWK2-0136SI3 修正終了
    }

    //CWK2-0136SI3 修正開始
    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("termId = ");
        sb.append(termId);
        sb.append(", duringLoadFlag = ");
        sb.append(duringLoadFlag);

        int len;

        sb.append(", reqLoadList = {");
        len = reqLoadList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(reqLoadList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        sb.append(", spareInfoList = {");
        len = spareInfoList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(spareInfoList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        sb.append(", dataRefBuildList = {");
        len = dataRefBuildList.size();
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(dataRefBuildList.get(i)).toString();
            sb.append("}");
        }
        sb.append("}");

        sb.append(", storedBillBO = ");
        sb.append(storedBillBO);
        sb.append(", reconnectFlg = ");
        sb.append(reconnectFlg);

        return new String(sb);

    }
    //CWK2-0136SI3 修正終了

}

/*
 * $Log: InitialLoadingTermInfo.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */