package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] エンジン・蓄電池情報取得実行パラメータを表現するインターフェースです。</p>
 * <UL>
 * <LI>自ビルＥＮＧ設置情報取得（お客様端末）データアクセスオブジェクト</LI>
 * <LI>他ビルＥＮＧ設置情報取得（お客様端末）データアクセスオブジェクト</LI>
 * </UL></p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IEngStrgbatInfoGetBO extends IBusinessObject, IOptionDiv {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IEngStrgbatInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    String getBillId();


    /**
     * <p>[概 要] 端末管理IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    String getTermId();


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
     * <p>[詳 細] オプション区分がバーコード検索 (IOptionDiv.OPTION_BARCODE)
     * 時のみ使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置ID(監視装置ＩＤ)
     */
    String[] getDivId();


    /**
     * <p>[概 要] ユーザIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    String getUserId();
}

/*
 * $Log: IEngStrgbatInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */