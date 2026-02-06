package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 収容設備一覧取得処理、バーコード番号検索処理実行パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 以下のデータアクセスオブジェクトの実行パラメータです。
 * <UL>
 * <LI>お客様用監視設備資産管理会社検索データアクセスオブジェクト</LI>
 * <LI>ビル情報取得データアクセスオブジェクト</LI>
 * <LI>自ビルＥＮＧ設置情報取得（お客様端末）データアクセスオブジェクト</LI>
 * <LI>他ビルＥＮＧ設置情報取得（お客様端末）データアクセスオブジェクト</LI>
 * <LI>収容設備一覧（Ｍ系）取得データアクセスオブジェクト</LI>
 * <LI>収容設備一覧（Ｂ系）取得データアクセスオブジェクト</LI>
 * <LI>収容設備一覧（Ｂ系収容なし）取得データアクセスオブジェクト</LI>
 * <LI>供給先情報取得データアクセスオブジェクト</LI>
 * <LI>バーコード設備情報取得データアクセスオブジェクト</LI>
 * </UL></p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/02 CWK2-0044PT3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/08/02 伊藤正顕 CWK2-0044PT3 故障改修
 */
public interface IReceptEquipInfoGetBO extends IBusinessObject, IOptionDiv {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IReceptEquipInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    String getBillId();


    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     */
    void setBillId(String billId);


    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    int getSitenCd();


    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    int getEigyoCd();


    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    int[] getScCd();


    /**
     * <p>[概 要] 端末管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    String getTermId();


    /**
     * <p>[概 要] ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    String getUserId();


    /**
     * <p>[概 要] お客様ユーザか判定した結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様ユーザか判定した結果
     */
    boolean isCustomerUser();


    /**
     * <p>[概 要] 資産管理会社条件を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要の場合 true 不要は false を返す
     */
    boolean isNeededSisnkai();


    /**
     * <p>[概 要] 装置ID(監視装置ＩＤ)を返します。</p>
     * <p>[詳 細] オプション区分がバーコード検索 (<CODE>IOptionDiv.OPTION_BARCODE</CODE>)
     * 時のみ設定されています。<BR />
     * ビル検索 (<CODE>IOptionDiv.OPTION_BILL</CODE>),
     * メニュー起動(<CODE>IOptionDiv.OPTION_MENU</CODE>)
     * の場合は設定されていません。
     * </p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID(監視装置ＩＤ)
     */
    String[] getDivId();


    /**
     * <p>[概 要] 資産管理会社条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param neededSisnkai 資産管理会社条件
     */
    void setNeededSisnkai(boolean neededSisnkai);


    /**
     * <p>[概 要] 再表示制御処理フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @return 再表示制御処理フラグ
     */
    boolean isRedispCtrlFlg();


    /**
     * <p>[概 要] 設備変更有無フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0044PT3対応により追加。</p>
     * @return 設備変更有無フラグ
     */
    boolean isEquipChangeFlg();
}

/*
 * $Log: IReceptEquipInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */