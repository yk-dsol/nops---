package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 共有情報・ビル状態取得実行パラメータを表現するインターフェースです。</p>
 * <p>[詳 細] 以下のデータアクセスオブジェクトの実行パラメータです。
 * <UL>
 * <LI>共有警報（通信異常）情報取得データアクセスオブジェクト</LI>
 * <LI>共有警報（停電）情報取得（自ビル）データアクセスオブジェクト</LI>
 * <LI>共有警報（停電）情報取得（他ビル）データアクセスオブジェクト</LI>
 * <LI>共有警報（ＥＮＧ）情報取得データアクセスオブジェクト</LI>
 * <LI>共有警報（Ｂ系）情報取得（自ビル）データアクセスオブジェクト</LI>
 * <LI>共有警報（Ｂ系）情報取得（他ビル）データアクセスオブジェクト</LI>
 * <LI>ビル情報取得（入局中）有無取得データアクセスオブジェクト</LI>
 * <LI>ビル情報取得（特定作業・停電マスク中）有無取得データアクセスオブジェクト</LI>
 * <LI>ＲＥ試験中情報取得データアクセスオブジェクト</LI>
 * </UL></p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 */
public interface IComAlarmBilStatGetBO extends IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    String rcsid = "$Id: IComAlarmBilStatGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    String getBillId();


    /**
     * <p>[概 要] 資産管理会社条件を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要の場合 true 不要は false を返す
     */
    boolean isNeededSisnkai();


    /**
     * <p>[概 要] お客様ユーザか判定した結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様ユーザか判定した結果
     */
    boolean isCustomerUser();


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
}

/*
 * $Log: IComAlarmBilStatGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */