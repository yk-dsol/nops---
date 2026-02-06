package jp.co.ntt_f.ops.common.bizcomponent.supportclassification;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 対応分類情報検索の結果を格納するBOクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 監視サーバ、通信サーバ共通利用</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 *  <p>[履 歴] 2007/12/12　v3_2-35　新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/12 李 哲換 v3_2-35 初版
 */
public final class SupportInfoSelectResultBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoSelectResultBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応分類ＣＤです。
     */
    private short taioubunruiCd = NullValueConstants.SHORT_NULL;


    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportInfoSelectResultBO() {
        super();
    }

    /**
     * <p>[概 要] 対応分類ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ＣＤ
     */
    public short getTaioubunruiCd() {
        return taioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiCd 対応分類ＣＤ
     */
    public void setTaioubunruiCd(short newTaioubunruiCd) {
        this.taioubunruiCd = newTaioubunruiCd;
    }

    /**
     * <p>[概 要] 対応分類名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }


    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {

        if (newTaioubunruiNm == null) {
            this.taioubunruiNm = "";
        } else {
            this.taioubunruiNm = newTaioubunruiNm;
        }
    }

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("taioubunruiCd = [");
        sb.append(taioubunruiCd);
        sb.append("],");
        sb.append("taioubunruiNm = [");
        sb.append(taioubunruiNm);
        sb.append("]");

        return sb.toString();
    }



}

/*
 * $Log: SupportInfoSelectResultBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

