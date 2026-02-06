package jp.co.ntt_f.ops.message.cs.support.operatorfirstactionsupport.common;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備種別群コンボリストです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/12/20 v3_2-35 新規</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/12/20 尹 星晋 初版
 */
public class OpeFstActSptComSotisbtComboBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeFstActSptComSotisbtComboBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 装置種別群ＣＤです。
     */
    private int sotisbtCd = NullValueConstants.INT_NULL;
    /**
     * 装置種別群名称です。
     */
    private String sotisbtNm = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeFstActSptComSotisbtComboBO() {
        super();
    }

    /**
     * <p>[概 要] 装置種別群ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群ＣＤ
     */
    public int getSotisbtCd() {
        return sotisbtCd;
    }
    /**
     * <p>[概 要] 装置種別群ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtCd 装置種別群ＣＤ
     */
    public void setSotisbtCD(int newSotisbtCd) {
        this.sotisbtCd = newSotisbtCd;
    }
    /**
     * <p>[概 要] 装置種別群名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 装置種別群名称
     */
    public String getSotisbtNm() {
        return sotisbtNm;
    }
    /**
     * <p>[概 要] 装置種別群名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotisbtNm 装置種別群名称
     */
    public void setSotisbtNm(String newSotisbtNm) {
        this.sotisbtNm = newSotisbtNm;
    }
}

/*
 * $Log: OpeFstActSptComSotisbtComboBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
