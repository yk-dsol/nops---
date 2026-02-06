package jp.co.ntt_f.ops.message.cs.support.common;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] OPC表示区分変更機能BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/24 内海 淳 初版
 */
public class SupportOpcChangeListBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportOpcChangeListBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応基本情報東西OPC識別コードです。
     */
    private int taiouOpcSbtCd = NullValueConstants.INT_NULL;

    /**
     * OPC表示区分変更情報リストです。
     */
    private List supportOpcChangeList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportOpcChangeListBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public SupportOpcChangeListBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 対応基本情報東西OPC識別コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本情報東西OPC識別コード
     */
    public int getTaiouOpcSbtCd() {
        return taiouOpcSbtCd;
    }

    /**
     * <p>[概 要] 対応基本情報東西OPC識別コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouOpcSbtCd 対応基本情報東西OPC識別コード
     */
    public void setTaiouOpcSbtCd(int newTaiouOpcSbtCd) {
        taiouOpcSbtCd = newTaiouOpcSbtCd;
    }

    /**
     * <p>[概 要] OPC表示区分変更情報リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return OPC表示区分変更情報リスト
     */
    public List getSupportOpcChangeList() {
        return supportOpcChangeList;
    }

    /**
     * <p>[概 要] OPC表示区分変更情報リストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSupportOpcChangeList OPC表示区分変更情報リスト
     */
    public void setSupportOpcChangeList(List newSupportOpcChangeList) {
        supportOpcChangeList = newSupportOpcChangeList;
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
        sb.append(", taiouOpcSbtCd = ");
        sb.append(taiouOpcSbtCd);
        sb.append(", supportOpcChangeList = ");
        sb.append(supportOpcChangeList);

        return sb.toString();

    }
}

/*
 * $Log: SupportOpcChangeListBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
