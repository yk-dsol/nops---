package jp.co.ntt_f.ops.common.bizcomponent.data;

import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;

/**
 * <p>[概 要] 東スキーマ名格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 */
final class SchemaEastBO extends AbstractSchemaBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SchemaEastBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static SchemaEastBO instance = new SchemaEastBO();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private SchemaEastBO() {
        super(OpsSbtCdConstants.EAST);
    }

    /**
     * <p>[概 要] インスタンスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このクラスのインスタンス
     */
    static AbstractSchemaBO getInstance() {
        return instance;
    }
}

/*
 * $Log: SchemaEastBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
