package jp.co.ntt_f.ops.publishing.bizcomponent.support.operatorfirstactionsupport.NoticeInfoKanniPublish;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 配信先端末情報を表現します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/11 v3_2-35 新規
 *            2008/04/01  CW32-0418SI 修正</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/11 宮澤 宇寛 初版
 * @author 2008/04/01 宮澤 宇寛 CW32-0418SI 修正
 */
public final class PublishingTerminalBO implements IBusinessObject {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PublishingTerminalBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 端末管理ＩＤです。
     */
    private String termId = null;

    /**
     * 配信サーバＩＰアドレス
     */
    private String publishIpAddress = null;

    //CW32-0418SI 変更開始
    ///**
     //* 監視端末種別ＣＤです。
     //*/
    //private int ktermSbt = NullValueConstants.INT_NULL;

    /**
     * ユーザ区分ＣＤです。
     */
    private int userKbnCd = NullValueConstants.INT_NULL;

    /**
     * 監視端末ＩＰアドレスです。
     */
    private String termIpAddress = null;
    //CW32-0418SI 変更終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public PublishingTerminalBO() {
        super();
    }

    /**
     * <p>[概 要] 端末管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return termId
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
     * <p>[概 要] 配信サーバＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return publishIpAddress
     */
    public String getPublishIpAddress() {
        return publishIpAddress;
    }

    /**
     * <p>[概 要] 配信サーバＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newPublishIpAddress 配信サーバＩＰアドレス
     */
    public void setPublishIpAddress(String newPublishIpAddress) {
        publishIpAddress = newPublishIpAddress;
    }

    //CW32-0418SI 変更開始
    ///**
     //* <p>[概 要] 監視端末種別ＣＤを取得します。</p>
     //* <p>[詳 細] 特にありません。</p>
     //* <p>[備 考] 特にありません。</p>
     //* @return ktermSbt
     //*/
    //public int getKtermSbt() {
        //return ktermSbt;
    //}

    ///**
     //* <p>[概 要] 監視端末種別ＣＤを設定します。</p>
     //* <p>[詳 細] 特にありません。</p>
     //* <p>[備 考] 特にありません。</p>
     //* @param newKtermSbt 監視端末種別ＣＤ
     //*/
    //public void setKtermSbt(int newKtermSbt) {
        //ktermSbt = newKtermSbt;
    //}

    /**
     * <p>[概 要] ユーザ区分CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return userKbnCd
     */
    public int getUserKbnCd() {
        return userKbnCd;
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
     * <p>[概 要] 監視端末ＩＰアドレスを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return termIpAddress
     */
    public String getTermIpAddress() {
        return termIpAddress;
    }

    /**
     * <p>[概 要] 監視端末ＩＰアドレスを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermIpAddress 監視端末ＩＰアドレス
     */
    public void setTermIpAddress(String newTermIpAddress) {
        termIpAddress = newTermIpAddress;
    }

    //CW32-0418SI 変更終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", publishIpAddress = ");
        sb.append(publishIpAddress);
        //CW32-0418SI 変更開始
        //sb.append(", ktermSbt = ");
        //sb.append(ktermSbt);
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        sb.append(", termIpAddress = ");
        sb.append(termIpAddress);
        //CW32-0418SI 変更終了
        return sb.toString();

    }
}

/*
 * $Log: PublishingTerminalBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
