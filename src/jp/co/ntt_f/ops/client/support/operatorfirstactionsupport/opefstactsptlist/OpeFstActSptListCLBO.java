package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.opefstactsptlist;

import java.util.ArrayList;
import java.util.List;

import javax.swing.tree.DefaultMutableTreeNode;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] オペレータ初動サポート一覧画面持ち回データです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] </p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/11/09 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/17 胡 佳平  初版
 */
public class OpeFstActSptListCLBO {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptListCLBO.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";
    /**
     * 東西 OPC 識別 CD
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;
    /**
     * 対応分類の内容です。
     */
    private List taiouList = new ArrayList();
    /**
     * アラームの内容です。
     */
    private List noticList = new ArrayList();
    /**
     * 簡易しきい値の内容です。
     */
    private List kaniList = new ArrayList();
    /**
     * 対応分類条件の内容です。
     */
    private List taiouCondList = new ArrayList();
    /**
     * アラーム条件の内容です。
     */
    private List noticCondList = new ArrayList();
    /**
     * 簡易しきい値条件の内容です。
     */
    private List kaniCondList = new ArrayList();
    /**
     * treeの今選択のnodeです。
     */
    private DefaultMutableTreeNode treeSelect = null;
    /**
     * エラーの時、戻る用nodeです。
     */
    private DefaultMutableTreeNode backupTreeSelect = null;
    /**
     * treeとtable選択のフラッグです。
     */
    private int selectFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] アラーム条件の内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return アラーム条件の内容
     */
    public List getNoticCondList() {
        return noticCondList;
    }
    /**
     * <p>[概 要] アラーム条件の内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newAlarmJoukenList アラーム条件の内容
     */
    public void setNoticCondList(List newAlarmJoukenList) {
        noticCondList = newAlarmJoukenList;
    }
    /**
     * <p>[概 要] アラームの内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return アラームの内容
     */
    public List getNoticList() {
        return noticList;
    }
    /**
     * <p>[概 要] アラームの内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newAlarmList アラームの内容
     */
    public void setNoticList(List newAlarmList) {
        noticList = newAlarmList;
    }
    /**
     * <p>[概 要] 戻る用nodeを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 戻る用node
     */
    public DefaultMutableTreeNode getBackupTreeSelect() {
        return backupTreeSelect;
    }
    /**
     * <p>[概 要] 戻る用nodeを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newBackupTreeSelect 戻る用node
     */
    public void setBackupTreeSelect(DefaultMutableTreeNode newBackupTreeSelect) {
        backupTreeSelect = newBackupTreeSelect;
    }
    /**
     * <p>[概 要] 簡易しきい値条件の内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 簡易しきい値条件の内容
     */
    public List getKaniCondList() {
        return kaniCondList;
    }
    /**
     * <p>[概 要] 簡易しきい値条件の内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newKaniJoukenList 簡易しきい値条件の内容
     */
    public void setKaniCondList(List newKaniJoukenList) {
        kaniCondList = newKaniJoukenList;
    }
    /**
     * <p>[概 要] 簡易しきい値の内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 簡易しきい値の内容
     */
    public List getKaniList() {
        return kaniList;
    }
    /**
     * <p>[概 要] 簡易しきい値の内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newKaniList 簡易しきい値の内容
     */
    public void setKaniList(List newKaniList) {
        kaniList = newKaniList;
    }
    /**
     * <p>[概 要] 東西 OPC 識別 CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 東西 OPC 識別 CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }
    /**
     * <p>[概 要] 東西 OPC 識別 CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newOpcSbtCd 東西 OPC 識別 CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }
    /**
     * <p>[概 要] 選択のフラッグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 選択のフラッグ
     */
    public int getSelectFlg() {
        return selectFlg;
    }
    /**
     * <p>[概 要] 選択のフラッグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newSelectFlg 選択のフラッグ
     */
    public void setSelectFlg(int newSelectFlg) {
        selectFlg = newSelectFlg;
    }
    /**
     * <p>[概 要]  対応分類条件の内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return  対応分類条件の内容
     */
    public List getTaiouCondList() {
        return taiouCondList;
    }
    /**
     * <p>[概 要]  対応分類条件の内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newTaiouJoukenList  対応分類条件の内容
     */
    public void setTaiouCondList(List newTaiouJoukenList) {
        taiouCondList = newTaiouJoukenList;
    }
    /**
     * <p>[概 要] 対応分類の内容を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 対応分類の内容
     */
    public List getTaiouList() {
        return taiouList;
    }
    /**
     * <p>[概 要] 対応分類の内容を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newTaiouList 対応分類の内容
     */
    public void setTaiouList(List newTaiouList) {
        taiouList = newTaiouList;
    }
    /**
     * <p>[概 要] 今選択のnodeを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @return 今選択のnode
     */
    public DefaultMutableTreeNode getTreeSelect() {
        return treeSelect;
    }
    /**
     * <p>[概 要] 今選択のnodeを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 画面表示あり。</p>
     * @param newTreeSelect 今選択のnode
     */
    public void setTreeSelect(DefaultMutableTreeNode newTreeSelect) {
        treeSelect = newTreeSelect;
    }
}

/*
 * $Log: OpeFstActSptListCLBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */

