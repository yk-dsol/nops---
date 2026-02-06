package jp.co.ntt_f.ops.message.cs.monitoring.gensttn.opestatinfo;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 設備運転状況項目取得情報結果電文です。</p>
 * <p>[詳 細] 設備運転状況項目取得情報の結果のためのＣＳ電文クラスです。
 *            設備運転状況項目取得情報の結果がこのクラスを通じてクライアント側へ返されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class OpeStatSelectRsltMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatSelectRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 件数です。
     */
    private int infoRsltCnt = 0;

    /**
     * 試験項目名称です。
     */
    private String sknKomokuNm = null;

    /**
     * 処理番号です。
     */
    private String shoriNo = null;

    /**
     * 親監視装置ＩＤです。
     */
    private String parentSotiId;

    /**
     * 子監視装置ＩＤです。
     */
    private String childSotiId;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatSelectRsltMsgBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public OpeStatSelectRsltMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInfoRsltCnt 件数
     */
    public void setInfoRsltCnt(int newInfoRsltCnt) {
        infoRsltCnt = newInfoRsltCnt;
    }

    /**
     * <p>[概 要] 件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 件数
     */
    public int getInfoRsltCnt() {
        return infoRsltCnt;
    }

    /**
     * <p>[概 要] 試験項目名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSknKomokuNm 試験項目名称
     */
    public void setSknKomokuNm(String newSknKomokuNm) {
        sknKomokuNm = newSknKomokuNm;
    }

    /**
     * <p>[概 要] 試験項目名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 試験項目名称
     */
    public String getSknKomokuNm() {
        return sknKomokuNm;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        shoriNo = newShoriNo;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 親監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentSotiId 親監視装置ＩＤ
     */
    public void setParentSotiId(String newParentSotiId) {
        parentSotiId = newParentSotiId;
    }

    /**
     * <p>[概 要] 親監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 親監視装置ＩＤ
     */
    public String getParentSotiId() {
        return parentSotiId;
    }

    /**
     * <p>[概 要] 子監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newChildSotiId 子監視装置ＩＤ
     */
    public void setChildSotiId(String newChildSotiId) {
        childSotiId = newChildSotiId;
    }

    /**
     * <p>[概 要] 子監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 子監視装置ＩＤ
     */
    public String getChildSotiId() {
        return childSotiId;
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
        sb.append(", infoRsltCnt = ");
        sb.append(infoRsltCnt);
        sb.append(", sknKomokuNm = ");
        sb.append(sknKomokuNm);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);
        sb.append(", parentSotiId = ");
        sb.append(parentSotiId);
        sb.append(", childSotiId = ");
        sb.append(childSotiId);

        return sb.toString();
    }

}

/*
 * $Log: OpeStatSelectRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */