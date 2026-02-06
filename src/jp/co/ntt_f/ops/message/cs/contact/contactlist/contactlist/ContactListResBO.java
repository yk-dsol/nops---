package jp.co.ntt_f.ops.message.cs.contact.contactlist.contactlist;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 連絡先一覧表示情報検索用レスポンスBOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/4/07 CWK2-0030 SI4 対応。</p>
 * <p>[環 境] Java2SDK 1.3.1, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 武正 貴嗣
 */
public class ContactListResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ContactListResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";


    /**
     * 連絡先情報です。
     */
    private ContactListResDataBO[] contactListResDataBO = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ContactListResBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 電文共通項目のみコピーします。
     *            また、発生時刻を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピーの基になるメッセージ
     */
    public ContactListResBO(AbstractCsMessage requestMessage) {
    	super(requestMessage);
    }

    /**
     * <p>[概 要] 連絡先情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先情報
     */
    public ContactListResDataBO[] getContactListResDataBO() {
        return contactListResDataBO;
    }
    /**
     * <p>[概 要] 連絡先情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContactListResDataBO 連絡先情報
     */
    public void setContactListResDataBO(
            ContactListResDataBO[] newContactListResDataBO) {
    	contactListResDataBO = newContactListResDataBO;
    }
}

/*
 * $Log: ContactListResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
