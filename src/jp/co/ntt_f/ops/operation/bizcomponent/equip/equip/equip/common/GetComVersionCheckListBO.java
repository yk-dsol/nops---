package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 全国共通データバージョン差異比較結果リスト格納用クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/12/14 CWK2-0026S後 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/12/14 中村 哲也 初版
 */
public final class GetComVersionCheckListBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GetComVersionCheckListBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 設備テーブル名です。
     */
    public static final String SETUBI_TABLE_NAME = "SETUBI_TABLE_NAME";

    /**
     * バージョンNoです。
     */
    public static final String VERSION_NO = "VERSION_NO";

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 全国共通データバージョン管理側、監視側一致リストです。
     */
    private List matchList;

    /**
     * 全国共通データバージョン管理側、監視側不一致リストです。
     */
    private List unMatchList;

    /**
     * 全国共通データバージョンCSVファイル名です。
     */
    private String comnVerCSVFileName;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "GETCOMVERSIONCHECKLIST_PARAM_KEY";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GetComVersionCheckListBO() {
    }

    /**
     * <p>[概 要] 全国共通データバージョン管理側、監視側一致リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 一致リスト
     */
    public List getMatchList() {
        return matchList;
    }

    /**
     * <p>[概 要] 全国共通データバージョン管理側、監視側一致リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMatchList 一致リスト
     */
    public void setMatchList(List newMatchList) {
        this.matchList = newMatchList;
    }

    /**
     * <p>[概 要] 全国共通データバージョン管理側、監視側不一致リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 不一致リスト
     */
    public List getUnMatchList() {
        return unMatchList;
    }

    /**
     * <p>[概 要] 全国共通データバージョン管理側、監視側不一致リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUnMatchList 不一致リスト
     */
    public void setUnMatchList(List newUnMatchList) {
        this.unMatchList = newUnMatchList;
    }

    /**
     * <p>[概 要] 全国共通データバージョンCSVファイル名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全国共通データバージョンCSVファイル名
     */
    public String getComnVerCSVFileName() {
        return comnVerCSVFileName;
    }

    /**
     * <p>[概 要] 全国共通データバージョンCSVファイル名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComnVerCSVFileName 全国共通データバージョンCSVファイル名
     */
    public void setComnVerCSVFileName(String newComnVerCSVFileName) {
        this.comnVerCSVFileName = newComnVerCSVFileName;
    }

    /**
     * <p>[概 要] ユーザIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

}

/*
 * $Log: GetComVersionCheckListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
