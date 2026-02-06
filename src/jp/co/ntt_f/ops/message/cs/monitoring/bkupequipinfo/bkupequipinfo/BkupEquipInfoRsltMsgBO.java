package jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] Ｂ系装置情報結果電文です。</p>
 * <p>[詳 細] Ｂ系装置情報の結果のためのＣＳ電文クラスです。
 *            Ｂ系装置情報の結果がこのクラスを通じてクライアント側へ返されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class BkupEquipInfoRsltMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupEquipInfoRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * Ｂ系装置情報ヘッダ情報です。
     */
    private BkupEquipInfoRsltMsgHeaderBO beInfoRsltHeaderBO = null;

    /**
     * Ｂ系装置情報ボディ情報です。
     */
    private ArrayList arrayBeInfoRsltBody = null;

    /**
     * Ｂ系装置情報ボディ件数です。
     */
    private int beInfoRsltBodyCnt = 0;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkupEquipInfoRsltMsgBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public BkupEquipInfoRsltMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] Ｂ系装置情報ヘッダ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeInfoRsltHeaderBO Ｂ系装置情報ヘッダ情報
     */
    public void setBeInfoRsltHeaderBO(BkupEquipInfoRsltMsgHeaderBO newBeInfoRsltHeaderBO) {
        beInfoRsltHeaderBO = newBeInfoRsltHeaderBO;
    }

    /**
     * <p>[概 要] Ｂ系装置情報ボディ情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newArrayBeInfoRsltBody Ｂ系装置情報ボディ情報
     */
    public void setArrayBeInfoRsltBody(ArrayList newArrayBeInfoRsltBody) {
        arrayBeInfoRsltBody = newArrayBeInfoRsltBody;
    }

    /**
     * <p>[概 要] Ｂ系装置情報ボディ件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeInfoRsltBodyCnt Ｂ系装置情報ボディ件数
     */
    public void setBeInfoRsltBodyCnt(int newBeInfoRsltBodyCnt) {
        beInfoRsltBodyCnt = newBeInfoRsltBodyCnt;
    }

    /**
     * <p>[概 要] Ｂ系装置情報ヘッダ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置情報ヘッダ情報
     */
    public BkupEquipInfoRsltMsgHeaderBO getBeInfoRsltHeaderBO() {
        return beInfoRsltHeaderBO;
    }

    /**
     * <p>[概 要] Ｂ系装置情報ボディ情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置情報ボディ情報
     */
    public ArrayList getArrayBeInfoRsltBody() {
        return arrayBeInfoRsltBody;
    }

    /**
     * <p>[概 要] Ｂ系装置情報ボディ件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置情報ボディ件数
     */
    public int getBeInfoRsltBodyCnt() {
        return beInfoRsltBodyCnt;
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
        sb.append(", beInfoRsltHeaderBO = {");
        sb.append(beInfoRsltHeaderBO);
        sb.append("}, arrayBeInfoRsltBody = {");
        int size = (arrayBeInfoRsltBody != null ? arrayBeInfoRsltBody.size() : 0);
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(arrayBeInfoRsltBody.get(i).toString());
            sb.append("}");
        }
        sb.append("}, beInfoRsltBodyCnt = ");
        sb.append(beInfoRsltBodyCnt);

        return sb.toString();
    }

}

/*
 * $Log: BkupEquipInfoRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */