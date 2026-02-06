package jp.co.ntt_f.ops.message.cs.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 東西OPC識別CD検索要求電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/11/30 III-V1-5-11 新規</p>
 * <p>Copyright(c) 2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 2017/11/30 陳 ろ 初版
 */
public class SsoBrowserGetOpcSbtCdReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * 東西OPC識別CD検索要求電文ＩＤです。
     */
    public static final String MESSAGE_ID = "BZ0001";

    /**
     * 分岐タイプ(県域支店CD)です。
     */
    public static final int EIGYO_CD = 1;

    /**
     * 分岐タイプ(ブロック支店CD)です。
     */
    public static final int SITEN_CD = 2;

    /**
     * 分岐タイプ(ビルID)です。
     */
    public static final int BILL_ID = 3;

    /**
     * 検索条件の分岐タイプです。
     */
    private int branchType;

    /**
     * 検索条件です。
     */
    private String searchCriteria;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SsoBrowserGetOpcSbtCdReqMsgBO() {

    }

    /**
     * <p>[概 要] 検索条件の分岐タイプを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件の分岐タイプ
     */
    public int getBranchType() {

        return branchType;
    }

    /**
     * <p>[概 要] 検索条件の分岐タイプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBranchType 検索条件の分岐タイプ
     */
    public void setBranchType(int newBranchType) {

        this.branchType = newBranchType;
    }

    /**
     * <p>[概 要] 検索条件を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件
     */
    public String getSearchCriteria() {

        return searchCriteria;
    }

    /**
     * <p>[概 要] 検索条件を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSearchCriteria 検索条件
     */
    public void setSearchCriteria(String newSearchCriteria) {

        this.searchCriteria = newSearchCriteria;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        sb.append(", branchType = ");
        sb.append(branchType);
        sb.append(", searchCriteria = ");
        sb.append(searchCriteria);
        return sb.toString();
    }
}

/*
 * $Log$
 */