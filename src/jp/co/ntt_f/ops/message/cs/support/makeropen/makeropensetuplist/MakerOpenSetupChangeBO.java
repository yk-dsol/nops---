package jp.co.ntt_f.ops.message.cs.support.makeropen.makeropensetuplist;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] メーカ公開設定情報変更BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class MakerOpenSetupChangeBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakerOpenSetupChangeBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF5100";

    /**
     * 登録するレコードを保持するリストです。
     */
    private List recordList;

    /**
     * 登録件数です。
     */
    private int resultCount;

    /**
     * 対応基本ＩＤを指定するキーです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * メーカ名ＣＤを指定するキーです。
     */
    public static final  String MAKER_CD_KEY = "MAKER_CD";

    /**
     * メーカ名称を指定するキーです。
     */
    public static final String MAKER_NM_KEY = "MAKER_NM";

    /**
     * 登録を表す区分です。
     */
    public static final  int DELETE = 0;

    /**
     * 削除を表す区分です。
     */
    public static final int ENTRY = 1;

    /**
     * 登録か削除かを表す区分です。
     */
     private int changeDiv;

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage  コピーの基になるメッセージ
     */
    public MakerOpenSetupChangeBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MakerOpenSetupChangeBO() {
        super();
        setMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] 対応基本ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ＩＤ
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ＩＤ
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 登録するレコードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecordList 登録レコード
     */
    public void setRecordList(List newRecordList) {
        // 登録レコードを保存
        recordList = newRecordList;

        // 登録レコードの件数を更新
        resultCount = recordList.size();
    }

    /**
     * <p>[概 要] 登録するレコードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録レコード
     */
    public List getRecordList() {
        return recordList;
    }

    /**
     * <p>[概 要] 登録件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録件数
     */
    public int getResultCount() {
        return resultCount;
    }

    /**
     * <p>[概 要] 登録件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultCount 登録件数
     */
    public void setResultCount(int newResultCount) {
        resultCount = newResultCount;
    }
    /**
     * <p>[概 要] 登録／削除区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録／削除区分
     */
    public int getChangeDiv() {
        return changeDiv;
    }
    /**
     * <p>[概 要] 登録／削除区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChangeDiv 登録／削除区分
     */
    public void setChangeDiv(int newChangeDiv) {
        changeDiv = newChangeDiv;
    }
}

/*
 * $Log: MakerOpenSetupChangeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
