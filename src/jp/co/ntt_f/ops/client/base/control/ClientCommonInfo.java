package jp.co.ntt_f.ops.client.base.control;

import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 端末共通情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/03/08 II-V1-5-7 変更</p>
 * <p>[履 歴] 2017/06/01 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005, 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.3 $</p>
 * @author 西村 正英
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2017/06/01 土屋 裕児  III-V1-5-1 変更
 */
public final class ClientCommonInfo {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ClientCommonInfo.java,v 1.3 2017/06/14 04:42:11 y-tuchiya Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static ClientCommonInfo thisInstance = new ClientCommonInfo();

    /**
     * ユーザ ID です。
     */
    private String userId;

    /**
     * ユーザ名称です。
     */
    private String userName;

    /**
     * ユーザ区分コードです。
     */
    private int userKbnCd = NullValueConstants.INT_NULL;

    /**
     * 東西 OPC 区分です。
     */
    private int opcKbn = NullValueConstants.INT_NULL;

    /**
     * ブロック支店コードです。
     */
    private int[] sitenCd;

    /**
     * 県域支店コードです。
     */
    private int[] eigyoCd;

    /**
     * サービスセンタコードです。
     */
    private int[] scCd;

    /**
     * 資産管理会社コードです。
     */
    private int sisnKaiCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業本部コードです。
     */
    private int sisnJghbCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業部コードです。
     */
    private int sisnJgbuCd = NullValueConstants.INT_NULL;

    /**
     * 資産管理事業所コードです。
     */
    private int sisnJgshCd = NullValueConstants.INT_NULL;

    /**
     * メーカコードです。
     */
    private int makerCd = NullValueConstants.INT_NULL;

    /**
     * 接続先 OPC 区分です。
     */
    private String connOpcKbn;

    /**
     * 機能番号です。
     */
    private int[] functionNo;

    /**
     * 端末ホスト名です。
     */
    private String termHostName;

    /**
     * 端末 IP アドレスです。
     */
    private String termIpAddrss;

    /**
     * 端末管理 ID です。
     */
    private String termId;

    /**
     * 個人ユーザ ID です。
     */
    private String personalUserId;

    /**
     * 個人氏名（漢字）です。
     */
    private String personalUserName;

    /**
     * 個人氏名（ふりがな）です。
     */
    private String personalFurigana;

    /**
     * 会社です。
     */
    private String companyNm;

    /**
     * 部署です。
     */
    private String busyoNm;

    /**
     * 東 OPC 激甚フラグです。
     */
    private int eastOpcSvreFlag = NullValueConstants.INT_NULL;

    /**
     * 西 OPC 激甚フラグです。
     */
    private int westOpcSvreFlag = NullValueConstants.INT_NULL;

    /**
     * アクセスチケットです。
     */
    private String accessTicket;

    // II-V1-5-7 削除開始
    ///**
    // * 地図情報表示システムフラグです。
    // */
    //private boolean mapSystemFlag;
    // II-V1-5-7 削除終了

    /**
     * 端末種別名称です。
     */
    private String termKindName;
    
    // III-V1-5-1 追加開始
    /**
     * サイト切替切戻機能として起動されたことの確認用フラグ
     * 備考：trueがサイト切替切戻機能での実行
     */
    private boolean isSwitchSiteFlg = false;
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private ClientCommonInfo() {
    }


    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    public static ClientCommonInfo getInstance() {
        return thisInstance;
    }


    /**
     * <p>[概 要] ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ ID
     */
    public String getUserId() {
        return userId;
    }


    /**
     * <p>[概 要] ユーザ名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ名称
     */
    public String getUserName() {
        return userName;
    }


    /**
     * <p>[概 要] ユーザ区分コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分コード
     */
    public int getUserKbnCd() {
        return userKbnCd;
    }


    /**
     * <p>[概 要] 東西 OPC 区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西 OPC 区分
     */
    public int getOpcKbn() {
        return opcKbn;
    }


    /**
     * <p>[概 要] ブロック支店コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店コード
     */
    public int[] getSitenCd() {
        return sitenCd;
    }


    /**
     * <p>[概 要] 県域支店コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店コード
     */
    public int[] getEigyoCd() {
        return eigyoCd;
    }


    /**
     * <p>[概 要] サービスセンタコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタコード
     */
    public int[] getScCd() {
        return scCd;
    }


    /**
     * <p>[概 要] 資産管理会社コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社コード
     */
    public int getSisnKaiCd() {
        return sisnKaiCd;
    }


    /**
     * <p>[概 要] 資産管理事業本部コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業本部コード
     */
    public int getSisnJghbCd() {
        return sisnJghbCd;
    }


    /**
     * <p>[概 要] 資産管理事業部コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業部コード
     */
    public int getSisnJgbuCd() {
        return sisnJgbuCd;
    }


    /**
     * <p>[概 要] 資産管理事業所コードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理事業所コード
     */
    public int getSisnJgshCd() {
        return sisnJgshCd;
    }


    /**
     * <p>[概 要] メーカコードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカコード
     */
    public int getMakerCd() {
        return makerCd;
    }


    /**
     * <p>[概 要] 接続先 OPC 区分を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 接続先 OPC 区分
     */
    public String getConnOpcKbn() {
        return connOpcKbn;
    }


    /**
     * <p>[概 要] 機能番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能番号
     */
    public int[] getFunctionNo() {
        return functionNo;
    }


    /**
     * <p>[概 要] 端末ホスト名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末ホスト名
     */
    public String getTermHostName() {
        return termHostName;
    }


    /**
     * <p>[概 要] 端末 IP アドレスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末 IP アドレス
     */
    public String getTermIpAddrss() {
        return termIpAddrss;
    }


    /**
     * <p>[概 要] 端末管理 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理 ID
     */
    public String getTermId() {
        return termId;
    }


    /**
     * <p>[概 要] 個人ユーザ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザ ID
     */
    public String getPersonalUserId() {
        return personalUserId;
    }


    /**
     * <p>[概 要] 個人氏名（漢字）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人氏名（漢字）
     */
    public String getPersonalUserName() {
        return personalUserName;
    }


    /**
     * <p>[概 要] 個人氏名（ふりがな）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人氏名（ふりがな）
     */
    public String getPersonalFurigana() {
        return personalFurigana;
    }


    /**
     * <p>[概 要] 会社を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社
     */
    public String getCompanyNm() {
        return companyNm;
    }


    /**
     * <p>[概 要] 部署を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署
     */
    public String getBusyoNm() {
        return busyoNm;
    }


    /**
     * <p>[概 要] 東 OPC 激甚フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東 OPC 激甚フラグ
     */
    public int getEastOpcSvreFlag() {
        return eastOpcSvreFlag;
    }


    /**
     * <p>[概 要] 西 OPC 激甚フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 西 OPC 激甚フラグ
     */
    public int getWestOpcSvreFlag() {
        return westOpcSvreFlag;
    }


    /**
     * <p>[概 要] アクセスチケットを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アクセスチケット
     */
    public String getAccessTicket() {
        return accessTicket;
    }


    /**
     * <p>[概 要] 地図情報表示システムフラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 削除</p>
     * @return 地図情報表示システムが存在する場合は true、そうでなければ false
     */
    //public boolean isMapSystemFlag() {
    //    return mapSystemFlag;
    //}


    /**
     * <p>[概 要] 端末種別名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末種別名称
     */
    public String getTermKindName() {
        return termKindName;
    }


    /**
     * <p>[概 要] ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザ ID
     */
    public void setUserId(String newUserId) {
        userId = newUserId;
    }


    /**
     * <p>[概 要] ユーザ名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserName ユーザ名称
     */
    public void setUserName(String newUserName) {
        userName = newUserName;
    }


    /**
     * <p>[概 要] ユーザ区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分コード
     */
    public void setUserKbnCd(int newUserKbnCd) {
        userKbnCd = newUserKbnCd;
    }


    /**
     * <p>[概 要] 東西 OPC 区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcKbn 東西 OPC 区分
     */
    public void setOpcKbn(int newOpcKbn) {
        opcKbn = newOpcKbn;
    }


    /**
     * <p>[概 要] ブロック支店コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店コード
     */
    public void setSitenCd(int[] newSitenCd) {
        sitenCd = newSitenCd;
    }


    /**
     * <p>[概 要] 県域支店コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店コード
     */
    public void setEigyoCd(int[] newEigyoCd) {
        eigyoCd = newEigyoCd;
    }


    /**
     * <p>[概 要] サービスセンタコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタコード
     */
    public void setScCd(int[] newScCd) {
        scCd = newScCd;
    }


    /**
     * <p>[概 要] 資産管理会社コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisanKaiCd 資産管理会社コード
     */
    public void setSisnKaiCd(int newSisanKaiCd) {
        sisnKaiCd = newSisanKaiCd;
    }


    /**
     * <p>[概 要] 資産管理事業本部コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnJghbCd 資産管理事業本部コード
     */
    public void setSisnJghbCd(int newSisnJghbCd) {
        sisnJghbCd = newSisnJghbCd;
    }


    /**
     * <p>[概 要] 資産管理事業部コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnJgbuCd 資産管理事業部コード
     */
    public void setSisnJgbuCd(int newSisnJgbuCd) {
        sisnJgbuCd = newSisnJgbuCd;
    }


    /**
     * <p>[概 要] 資産管理事業所コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnJgshCd 資産管理事業所コード
     */
    public void setSisnJgshCd(int newSisnJgshCd) {
        sisnJgshCd = newSisnJgshCd;
    }


    /**
     * <p>[概 要] メーカコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMakerCd メーカコード
     */
    public void setMakerCd(int newMakerCd) {
        makerCd = newMakerCd;
    }


    /**
     * <p>[概 要] 接続先 OPC 区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newConnOpcKbn 接続先 OPC 区分
     */
    public void setConnOpcKbn(String newConnOpcKbn) {
        connOpcKbn = newConnOpcKbn;
    }


    /**
     * <p>[概 要] 機能番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFunctionNo 機能番号
     */
    public void setFunctionNo(int[] newFunctionNo) {
        functionNo = newFunctionNo;
    }


    /**
     * <p>[概 要] 端末ホスト名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermHostName 端末ホスト名
     */
    public void setTermHostName(String newTermHostName) {
        termHostName = newTermHostName;
    }


    /**
     * <p>[概 要] 端末 IP アドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermIpAddrss 端末 IP アドレス
     */
    public void setTermIpAddrss(String newTermIpAddrss) {
        termIpAddrss = newTermIpAddrss;
    }


    /**
     * <p>[概 要] 端末管理 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理 ID
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }


    /**
     * <p>[概 要] 個人ユーザ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserId 個人ユーザ ID
     */
    public void setPersonalUserId(String newPersonalUserId) {
        personalUserId = newPersonalUserId;
    }


    /**
     * <p>[概 要] 個人氏名（漢字）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalUserName 個人氏名（漢字）
     */
    public void setPersonalUserName(String newPersonalUserName) {
        personalUserName = newPersonalUserName;
    }


    /**
     * <p>[概 要] 個人氏名（ふりがな）を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPersonalFurigana 個人氏名（ふりがな）
     */
    public void setPersonalFurigana(String newPersonalFurigana) {
        personalFurigana = newPersonalFurigana;
    }


    /**
     * <p>[概 要] 会社を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCompanyNm 会社
     */
    public void setCompanyNm(String newCompanyNm) {
        companyNm = newCompanyNm;
    }


    /**
     * <p>[概 要] 部署を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBusyoNm 部署
     */
    public void setBusyoNm(String newBusyoNm) {
        busyoNm = newBusyoNm;
    }


    /**
     * <p>[概 要] 東 OPC 激甚フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEastOpcSvreFlag 東 OPC 激甚フラグ
     */
    public void setEastOpcSvreFlag(int newEastOpcSvreFlag) {
        eastOpcSvreFlag = newEastOpcSvreFlag;
    }


    /**
     * <p>[概 要] 西 OPC 激甚フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWestOpcSvreFlag 西 OPC 激甚フラグ
     */
    public void setWestOpcSvreFlag(int newWestOpcSvreFlag) {
        westOpcSvreFlag = newWestOpcSvreFlag;
    }


    /**
     * <p>[概 要] アクセスチケットを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAccessTicket アクセスチケット
     */
    public void setAccessTicket(String newAccessTicket) {
        accessTicket = newAccessTicket;
    }


    /**
     * <p>[概 要] 地図情報表示システムフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 削除</p>
     * @param newMapSystemFlag 地図情報表示システムフラグ
     */
    //public void setMapSystemFlag(boolean newMapSystemFlag) {
    //    mapSystemFlag = newMapSystemFlag;
    //}


    /**
     * <p>[概 要] 端末種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermKindName 端末種別名称
     */
    public void setTermKindName(String newTermKindName) {
        termKindName = newTermKindName;
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] サイト切替切戻判断フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-2 追加</p>
     * @param isSwitchSiteFlg サイト切替切戻判断フラグ
     */
    public void setSwitchSiteFlg(boolean isSwitchSiteFlg) {
        this.isSwitchSiteFlg = isSwitchSiteFlg;
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] 通信及び配信時に全国監視端末かどうかを返します。</p>
     * <p>[詳 細] 監視端末ユーザ及び統制措置端末ユーザに関しては、
     *            東西OPCへの同時接続を行わない為、
     *            無条件で false を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全国監視端末なら true、そうでなければ false
     */
    public boolean isCommunicationAllAreasClient() {
        if (isMonitoringTerminalUser() || isRegulationTerminalUser()) {
            return false;
        }
        return isAllAreasClient();
    }


    /**
     * <p>[概 要] 全国監視端末かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全国監視端末なら true、そうでなければ false
     */
    public boolean isAllAreasClient() {
        return UserInfoUtil.isAllAreasClient(sitenCd, eastOpcSvreFlag, westOpcSvreFlag, userKbnCd);
    }


    /**
     * <p>[概 要] 監視端末ユーザかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視端末ユーザなら true、そうでなければ false
     */
    public boolean isMonitoringTerminalUser() {
        return UserInfoUtil.isMonitoringTerminalUser(userKbnCd);
    }


    /**
     * <p>[概 要] 統制措置端末ユーザかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 統制措置端末ユーザなら true、そうでなければ false
     */
    public boolean isRegulationTerminalUser() {
        return UserInfoUtil.isRegulationTerminalUser(userKbnCd);
    }


    /**
     * <p>[概 要] ログイン可能ユーザかどうかを返します。</p>
     * <p>[詳 細] 設備監視システムを利用できるユーザかどうかを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ログイン可能ユーザなら true、そうでなければ false
     */
    public boolean isAvailableUser() {
        return UserInfoUtil.isAvailableUser(userKbnCd);
    }


    /**
     * <p>[概 要] お客様ユーザかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様ユーザなら true、そうでなければ false
     */
    public boolean isCustomerUser() {
        return UserInfoUtil.isCustomerUser(userKbnCd);
    }


    /**
     * <p>[概 要] 個人ユーザとして識別されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個人ユーザとして識別されているなら true、そうでなければ false
     */
    public boolean isPersonalized() {
        return UserInfoUtil.isPersonalized(personalUserName);
    }


    /**
     * <p>[概 要] 激甚区分を返します。</p>
     * <p>[詳 細] 地図 AP に引き渡す激甚区分を判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚区分
     */
    public String getSvreKbn() {
        return UserInfoUtil.getSvreKbn(eastOpcSvreFlag, westOpcSvreFlag);
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] サイト切替切戻判断フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 追加</p>
     * @return isSwitchSiteFlg サイト切替切戻判断フラグ
     */
    public boolean isSwitchSiteFlg() {
        return isSwitchSiteFlg;
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] 端末共通情報を文字列に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 格納されている情報を文字列化します。</p>
     * @return 変換後の文字列
     */
    public String toString() {

        // 変換後の文字列格納領域
        StringBuffer buffer = new StringBuffer();

        buffer.append("userId = ");
        buffer.append(userId);
        buffer.append(", userName = ");
        buffer.append(userName);
        buffer.append(", userKbnCd = ");
        buffer.append(userKbnCd);
        buffer.append(", opcKbn = ");
        buffer.append(opcKbn);

        if (sitenCd != null) {
            for (int i = 0; i < sitenCd.length; i++) {
                buffer.append(", sitenCd[");
                buffer.append(i);
                buffer.append("] = ");
                buffer.append(sitenCd[i]);
            }
        } else {
            buffer.append(", sitenCd[] =");
            buffer.append(sitenCd);
        }

        if (eigyoCd != null) {
            for (int i = 0; i < eigyoCd.length; i++) {
                buffer.append(", eigyoCd[");
                buffer.append(i);
                buffer.append("] = ");
                buffer.append(eigyoCd[i]);
            }
        } else {
            buffer.append(", eigyoCd[] =");
            buffer.append(eigyoCd);
        }

        if (scCd != null) {
            for (int i = 0; i < scCd.length; i++) {
                buffer.append(", scCd[");
                buffer.append(i);
                buffer.append("] = ");
                buffer.append(scCd[i]);
            }
        } else {
            buffer.append(", scCd[] =");
            buffer.append(scCd);
        }

        buffer.append(", sisnKaiCd = ");
        buffer.append(sisnKaiCd);
        buffer.append(", sisnJghbCd = ");
        buffer.append(sisnJghbCd);
        buffer.append(", sisnJgbuCd = ");
        buffer.append(sisnJgbuCd);
        buffer.append(", sisnJgshCd = ");
        buffer.append(sisnJgshCd);
        buffer.append(", makerCd = ");
        buffer.append(makerCd);
        buffer.append(", connOpcKbn = ");
        buffer.append(connOpcKbn);

        if (functionNo != null) {
            for (int i = 0; i < functionNo.length; i++) {
                buffer.append(", functionNo[");
                buffer.append(i);
                buffer.append("] = ");
                buffer.append(functionNo[i]);
            }
        } else {
            buffer.append(", functionNo[] =");
            buffer.append(functionNo);
        }

        buffer.append(", termHostName = ");
        buffer.append(termHostName);
        buffer.append(", termIpAddrss = ");
        buffer.append(termIpAddrss);
        buffer.append(", termId = ");
        buffer.append(termId);
        buffer.append(", personalUserId = ");
        buffer.append(personalUserId);
        buffer.append(", personalUserName = ");
        buffer.append(personalUserName);
        buffer.append(", personalFurigana = ");
        buffer.append(personalFurigana);
        buffer.append(", companyNm = ");
        buffer.append(companyNm);
        buffer.append(", busyoNm = ");
        buffer.append(busyoNm);
        buffer.append(", eastOpcSvreFlag = ");
        buffer.append(eastOpcSvreFlag);
        buffer.append(", westOpcSvreFlag = ");
        buffer.append(westOpcSvreFlag);
        buffer.append(", accessTicket = ");
        buffer.append(accessTicket);
        // II-V1-5-7 削除開始
        //buffer.append(", mapSystemFlag = ");
        //buffer.append(mapSystemFlag);
        // II-V1-5-7 削除終了
        buffer.append(", termKindName = ");
        buffer.append(termKindName);

        // 変換後の文字列を返す
        return buffer.toString();

    }

}


/*
 * $Log: ClientCommonInfo.java,v $
 * Revision 1.3  2017/06/14 04:42:11  y-tuchiya
 * III-V1-5-1 サイト切替切戻機能 コメント反映(ログ、ダイアログは除く)
 *
 */