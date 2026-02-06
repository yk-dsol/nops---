package jp.co.ntt_f.ops.message.cs.support.supportcontact.telcontact;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;

/**
 * <p>[概 要] 電話お客様登録応答オブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 */
public class TelContactEntryResBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TelContactEntryResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応履歴登録内容(リスト)です。
     */
    private List historyDataBoList = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public TelContactEntryResBO() {
        super();
        historyDataBoList = new ArrayList();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public TelContactEntryResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        historyDataBoList = new ArrayList();
    }

    /**
     * <p>[概 要] 対応履歴登録内容(リスト)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴登録内容(リスト)
     */
    public List getHistoryDataBoList() {
        return historyDataBoList;
    }

    /**
     * <p>[概 要] 対応履歴登録内容(リスト)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHistoryDataBoList 対応履歴登録内容(リスト)
     */
    public void setHistoryDataBoList(List newHistoryDataBoList) {
        historyDataBoList = newHistoryDataBoList;
    }

    /**
     * <p>[概 要] 対応履歴登録内容(リスト)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHistoryDataBo 対応履歴登録内容
     */
    public void addHistoryDataBoList(SComSupportBasicEntryBO newHistoryDataBo) {
        historyDataBoList.add(newHistoryDataBo);
    }
}

/*
 * $Log: TelContactEntryResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
