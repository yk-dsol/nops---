package jp.co.ntt_f.ops.client.monitoring.common.termmanage.cp;

import jp.co.ntt_f.ops.client.monitoring.base.AbstractMonitoringFrame;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import java.util.List;

/**
 * <p>[概 要] 監視端末管理の画面間パラメータを格納するクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 */

public final class TermManageCP {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermManageCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TermManageCP() { }

    /**
     * 監視画面オブジェクトです。
     */
    private AbstractMonitoringFrame frame = null;

    /**
     * 端末管理IDです。
     */
    private String termManageId = null;

    /**
     * 端末名称です。
     */
    private String termManageName = null;

    /**
     * 端末グループIDです。
     */
    private long termGroupId = NullValueConstants.LONG_NULL;

    /**
     * 監視パターンCDです。
     */
    private String monitorPtnCd = null;

    /**
     * 監視パターン名称です。
     */
    private String monitorPtnName = null;

    /**
     * 監視パターン名称です。
     */
    private String termGroupName = null;

    /**
     * ユーザ区分CDです。
     */
    private int userKbnCd = NullValueConstants.INT_NULL;

    /**
     * ブロック支店CDです。
     */
    private int blockCd;

    /**
     * ビルIDです。
     */
    private String buildId;

    /**
     * 資産管理会社CDです。
     */
    private int sisnkaiCd;

    /**
     * 監視解除エンジン行のコレクションです。
     */
    private List inCnclList = null;

    /**
     * <p>[概 要] ブロック支店CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getBlockCd() {
        return blockCd;
    }

    /**
     * <p>[概 要] ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBuildId() {
        return buildId;
    }

    /**
     * <p>[概 要] 監視画面オブジェクトを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視画面オブジェクト
     */
    public AbstractMonitoringFrame getFrame() {
        return frame;
    }

    /**
     * <p>[概 要] 監視解除エンジン行のコレクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視解除エンジン行のコレクション
     */
    public List getInCnclList() {
        return inCnclList;
    }

    /**
     * <p>[概 要] 監視パターンCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターンCD
     */
    public String getMonitorPtnCd() {
        return monitorPtnCd;
    }

    /**
     * <p>[概 要] 監視パターン名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視パターン名称
     */
    public String getMonitorPtnName() {
        return monitorPtnName;
    }

    /**
     * <p>[概 要] ユーザ区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分CD
     */
    public int getUserKbnCd() {
        return userKbnCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社CD
     */
    public int getSisnkaiCd() {
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] 端末グループIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループID
     */
    public long getTermGroupId() {
        return termGroupId;
    }

    /**
     * <p>[概 要] 端末グループ名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末グループ名称
     */
    public String getTermGroupName() {
        return termGroupName;
    }

    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    public String getTermManageId() {
        return termManageId;
    }

    /**
     * <p>[概 要] 端末名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末名称
     */
    public String getTermManageName() {
        return termManageName;
    }

    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlockCd ブロック支店CD
     */
    public void setBlockCd(int newBlockCd) {
        blockCd = newBlockCd;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBuildId ビルID
     */
    public void setBuildId(String newBuildId) {
        buildId = newBuildId;
    }

    /**
     * <p>[概 要] 監視画面オブジェクトを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFrame 監視画面オブジェクト
     */
    public void setFrame(AbstractMonitoringFrame newFrame) {
        frame = newFrame;
    }

    /**
     * <p>[概 要] 監視解除エンジン行のコレクションを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInCnclList 監視解除エンジン行のコレクション
     */
    public void setInCnclList(List newInCnclList) {
        inCnclList = newInCnclList;
    }

    /**
     * <p>[概 要] 監視パターンCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorPtnCd 監視パターンCD
     */
    public void setMonitorPtnCd(String newMonitorPtnCd) {
        monitorPtnCd = newMonitorPtnCd;
    }

    /**
     * <p>[概 要] 監視パターン名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorPtnName 監視パターン名称
     */
    public void setMonitorPtnName(String newMonitorPtnName) {
        monitorPtnName = newMonitorPtnName;
    }

    /**
     * <p>[概 要] ユーザ区分CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分CD
     */
    public void setUserKbnCd(int newUserKbnCd) {
        userKbnCd = newUserKbnCd;
    }

    /**
     * <p>[概 要] 資産管理会社CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiCd 資産管理会社CD
     */
    public void setSisnkaiCd(int newSisnkaiCd) {
        sisnkaiCd = newSisnkaiCd;
    }

    /**
     * <p>[概 要] 端末グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGroupId 端末グループID
     */
    public void setTermGroupId(long newTermGroupId) {
        termGroupId = newTermGroupId;
    }

    /**
     * <p>[概 要] 端末グループ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermGroupName 端末グループ名称
     */
    public void setTermGroupName(String newTermGroupName) {
        termGroupName = newTermGroupName;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermManageId 端末管理ID
     */
    public void setTermManageId(String newTermManageId) {
        termManageId = newTermManageId;
    }

    /**
     * <p>[概 要] 端末名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermManageName 端末管理名称
     */
    public void setTermManageName(String newTermManageName) {
        termManageName = newTermManageName;
    }
}

/*
 * $Log: TermManageCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
