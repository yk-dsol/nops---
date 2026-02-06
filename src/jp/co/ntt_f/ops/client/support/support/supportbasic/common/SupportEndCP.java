package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応完了者情報です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 宋 万発
 */
public class SupportEndCP
        implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportEndCP.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 会社名(対応完了)です。
     */
    private String taiouEndKnm;

    /**
     * 部署名(対応完了)です。
     */
    private String taiouEndBnm;

    /**
     * 担当者(対応完了)です。
     */
    private String taiouEndNm;

    /**
     * 対応完了日時です。
     */
    private Timestamp taiouKanMdt;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportEndCP() {
        super();
    }

    /**
     * <p>[概 要] 会社名(対応完了)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 会社名(対応完了)
     */
    public String getTaiouEndKnm() {
        return taiouEndKnm;
    }

    /**
     * <p>[概 要] 会社名(対応完了)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouEndKnm 会社名(対応完了)
     */
    public void setTaiouEndKnm(String newTaiouEndKnm) {
        taiouEndKnm = newTaiouEndKnm;
    }

    /**
     * <p>[概 要] 部署名(対応完了)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 部署名(対応完了)
     */
    public String getTaiouEndBnm() {
        return taiouEndBnm;
    }

    /**
     * <p>[概 要] 部署名(対応完了)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouEndBnm 部署名(対応完了)
     */
    public void setTaiouEndBnm(String newTaiouEndBnm) {
        taiouEndBnm = newTaiouEndBnm;
    }

    /**
     * <p>[概 要] 担当者(対応完了)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 担当者(対応完了)
     */
    public String getTaiouEndNm() {
        return taiouEndNm;
    }

    /**
     * <p>[概 要] 担当者(対応完了)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouEndNm 担当者(対応完了)
     */
    public void setTaiouEndNm(String newTaiouEndNm) {
        taiouEndNm = newTaiouEndNm;
    }

    /**
     * <p>[概 要] 対応完了日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応完了日時
     */
    public Timestamp getTaiouKanMdt() {
        return taiouKanMdt;
    }

    /**
     * <p>[概 要] 対応完了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouKanMdt 対応完了日時
     */
    public void setTaiouKanMdt(Timestamp newTaiouKanMdt) {
        taiouKanMdt = newTaiouKanMdt;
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
        sb.append(", taiouEndKnm = ");
        sb.append(taiouEndKnm);
        sb.append(", taiouEndBnm = ");
        sb.append(taiouEndBnm);
        sb.append(", taiouEndNm = ");
        sb.append(taiouEndNm);
        sb.append(", taiouKanMdt = ");
        sb.append(taiouKanMdt);

        return sb.toString();
    }

}

/*
 * $Log: SupportEndCP.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */