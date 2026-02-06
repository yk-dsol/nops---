package jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 収容情報詳細結果電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 */
public class AccomInfoDetailRsltMsgBO extends AbstractCsMessage {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 収容情報詳細ヘッダ情報(区間情報(至))です。
     */
    private AccomInfoDetailBO acInfoRsltHeaderBOover = null;

    /**
     * 収容情報詳細ヘッダ情報(区間情報(自))です。
     */
    private AccomInfoDetailBO acInfoRsltHeaderBOhere = null;

    /**
     * 収容情報詳細ボディ情報(収容情報)です。
     */
    private List arrayAccomInfoRsltBody = null;

    /**
     * IPアドレスです。
     */
    private String ipAddress;

    /**
     * 通信状況確認ボタンフラグです。
     */
    private boolean commBtnFlag = false;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AccomInfoDetailRsltMsgBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public AccomInfoDetailRsltMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[機 能] 収容情報詳細ボディ情報を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容情報詳細ボディ情報
     */
    public List getArrayAccomInfoRsltBody() {
        return arrayAccomInfoRsltBody;
    }

    /**
     * <p>[機 能] 収容情報詳細ボディ情報を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArrayAccomInfoRsltBody 収容情報詳細ボディ情報
     */
    public void setArrayAccomInfoRsltBody(List newArrayAccomInfoRsltBody) {
        this.arrayAccomInfoRsltBody = newArrayAccomInfoRsltBody;
    }

    /**
     * <p>[機 能] 収容情報詳細ヘッダ(至)情報を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容情報詳細ヘッダ(至)情報
     */
    public AccomInfoDetailBO getAcInfoRsltHeaderBOover() {
        return acInfoRsltHeaderBOover;
    }

    /**
     * <p>[機 能] 収容情報詳細ヘッダ(至)情報を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAcInfoRsltHeaderBOover 収容情報詳細ヘッダ(至)情報
     */
    public void setAcInfoRsltHeaderBOover(AccomInfoDetailBO newAcInfoRsltHeaderBOover) {
        this.acInfoRsltHeaderBOover = newAcInfoRsltHeaderBOover;
    }

    /**
     * <p>[機 能] 収容情報詳細ヘッダ(自)情報を取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容情報詳細ヘッダ(自)情報
     */
    public AccomInfoDetailBO getAcInfoRsltHeaderBOhere() {
        return acInfoRsltHeaderBOhere;
    }

    /**
     * <p>[機 能] 収容情報詳細ヘッダ(自)情報を設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAcInfoRsltHeaderBOhere 収容情報詳細ヘッダ(自)情報
     */
    public void setAcInfoRsltHeaderBOhere(AccomInfoDetailBO newAcInfoRsltHeaderBOhere) {
        this.acInfoRsltHeaderBOhere = newAcInfoRsltHeaderBOhere;
    }

    /**
     * <p>[機 能] IPアドレスを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return IPアドレス
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * <p>[機 能] IPアドレスを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newIpAddress IPアドレス
     */
    public void setIpAddress(String newIpAddress) {
        ipAddress = newIpAddress;
    }

    /**
     * <p>[機 能] 通信状況確認ボタンフラグを取得します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通信状況確認ボタンフラグ
     */
    public boolean isCommBtnFlag() {
        return commBtnFlag;
    }

    /**
     * <p>[機 能] 通信状況確認ボタンフラグを設定します。</p>
     * <p>[説 明] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCommBtnFlag 通信状況確認ボタンフラグ
     */
    public void setCommBtnFlag(boolean newCommBtnFlag) {
        commBtnFlag = newCommBtnFlag;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", acInfoRsltHeaderBOover = {");
        sb.append(acInfoRsltHeaderBOover);
        sb.append("}, acInfoRsltHeaderBOhere = {");
        sb.append(acInfoRsltHeaderBOhere);
        sb.append("}, arrayAccomInfoRsltBody = {");
        int size = (arrayAccomInfoRsltBody != null ? arrayAccomInfoRsltBody.size() : 0);
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(arrayAccomInfoRsltBody.get(i).toString());
            sb.append("}");
        }
        sb.append("}, ipAddress = ");
        sb.append(ipAddress);
        sb.append(", commBtnFlag = ");
        sb.append(commBtnFlag);

        return sb.toString();
    }
}

/*
 *$Log: AccomInfoDetailRsltMsgBO.java,v $
 *Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */